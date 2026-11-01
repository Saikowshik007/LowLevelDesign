import vehicles.VehicleType;

import java.util.*;

public class ClosestFirstStrategy implements AvailabilityStrategy {
    // Spot ids are allocated based on nearest first
    @Override
    public ParkingSpot getParkingSpot(List<ParkingSpot> parkingSpots, VehicleType vehicleType) {
        Collections.sort(parkingSpots, Comparator.comparing(parkingSpot -> parkingSpot.getParkingSpotId()));
        for (var parkingSpot : parkingSpots) {
            if (parkingSpot.isAvailable() && parkingSpot.getVehicleType().getSize() >= vehicleType.getSize()) {
                return parkingSpot;
            }
        }
        return null;
    }
}
