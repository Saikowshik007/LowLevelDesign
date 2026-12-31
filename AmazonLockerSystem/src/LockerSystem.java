import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LockerSystem {
    private final List<Compartment> compartments;

    private final ConcurrentHashMap<UUID, Compartment> allocatedMap;

    private final AllocationStrategy allocationStrategy;

    public LockerSystem(Map<Size, Integer> config, AllocationStrategy allocationStrategy) {
        compartments = new ArrayList<>();
        for (Map.Entry<Size, Integer> entry : config.entrySet()) {
            for (int i=0; i<entry.getValue(); i++) {
                Compartment compartment = new Compartment(entry.getKey());
                compartments.add(compartment);
            }
        }
        this.allocationStrategy = allocationStrategy;
        this.allocatedMap = new ConcurrentHashMap<>();
    }

    public synchronized Token insertPackage(Size size) {
        var compartment = this.allocationStrategy.allocate(size,this.compartments);
        if(compartment == null) {
            throw new IllegalStateException("Cannot find compartment for size " + size);
        }
        var token = compartment.addPackage();
        this.allocatedMap.put(token.getId(), compartment);
        return token;
    }

    public synchronized void pickup(UUID code) {
        var compartment = this.allocatedMap.get(code);
        compartment.removePackage(code);
        this.allocatedMap.remove(code);
    }

    public synchronized void releasePackages() {
        var openedCompartments = new ArrayList<Compartment>();
        var assignments = allocatedMap.values().iterator();
        while (assignments.hasNext()) {
            var compartment = assignments.next();
            if (compartment.getToken().isExpired()) {
                compartment.markOpen();
                assignments.remove();
                openedCompartments.add(compartment);
            }
        }

        // Simulate staff confirming removal from each opened compartment.
        for (Compartment compartment : openedCompartments) {
            compartment.releasePackage();
        }
    }
}
