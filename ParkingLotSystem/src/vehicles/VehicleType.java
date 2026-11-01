package vehicles;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum VehicleType {
    CAR(2),
    TRUCK(3),
    BIKE(1),
    OTHER(0);

    private final int size;
}
