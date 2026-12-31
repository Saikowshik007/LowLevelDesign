import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ExactMatchAllocation implements AllocationStrategy{
    @Override
    public Compartment allocate(Size size, List<Compartment> compartments) {
        for(Compartment compartment : compartments){
            if(compartment.getSize() == size && !compartment.isAllocated()){
                return compartment;
            }
        }
        return null;
    }
}
