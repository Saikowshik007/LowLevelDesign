import vehicles.VehicleType;
import java.time.Duration;

public interface TicketingStrategy {
    double calculateAmount(VehicleType vehicleType, Duration duration);
}
