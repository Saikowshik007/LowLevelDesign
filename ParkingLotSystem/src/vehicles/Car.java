package vehicles;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Car implements Vehicle {
    private final VehicleType vehicleType = VehicleType.CAR;

    private final String licensePlate;
}
