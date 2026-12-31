import java.util.Comparator;
import java.util.List;

public class GreedyAllocation implements AllocationStrategy {
    @Override
    public Compartment allocate(Size size, List<Compartment> compartments) {
        return compartments.stream()
                .filter(compartment -> !compartment.isAllocated())
                .filter(compartment -> compartment.getSize().getSize() >= size.getSize())
                .min(Comparator.comparingInt(compartment -> compartment.getSize().getSize()))
                .orElse(null);
    }
}
