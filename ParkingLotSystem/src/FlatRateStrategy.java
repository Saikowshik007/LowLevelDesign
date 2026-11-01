import vehicles.VehicleType;

import java.util.Map;
import java.time.Duration;

public class FlatRateStrategy implements TicketingStrategy {

    private final Map<VehicleType, Double> feeMap = Map.of(VehicleType.BIKE, 10.0, VehicleType.CAR, 12.0, VehicleType.TRUCK, 15.0);

    @Override
    public double calculateAmount(VehicleType vehicleType, Duration duration) {
        var rate = feeMap.get(vehicleType);
        if (rate == null || duration.isNegative()) {
            throw new IllegalArgumentException("Unsupported vehicle type or negative duration");
        }
        return duration.toHours() * rate;
    }
}
