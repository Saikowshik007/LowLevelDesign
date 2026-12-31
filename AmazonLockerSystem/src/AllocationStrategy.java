import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public interface AllocationStrategy {
    Compartment allocate(Size size, List<Compartment> compartments);
}
