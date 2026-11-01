import vehicles.VehicleType;

import java.util.List;

public interface AvailabilityStrategy {
    ParkingSpot getParkingSpot(List<ParkingSpot> parkingSpots, VehicleType vehicleType);
}
