package vehicles;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Truck implements Vehicle {
    private final VehicleType vehicleType = VehicleType.TRUCK;
    private final String licensePlate;
}
