package vehicles;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Bike implements Vehicle {
    private final VehicleType vehicleType = VehicleType.BIKE;

    private final String licensePlate;
}
