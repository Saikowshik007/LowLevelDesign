import vehicles.VehicleType;

import java.util.*;

public class SmallestFirstAvailability implements AvailabilityStrategy {

    @Override
    public ParkingSpot getParkingSpot(List<ParkingSpot> parkingSpots, VehicleType vehicleType) {
        Collections.sort(parkingSpots,
                Comparator.comparing(parkingSpot -> parkingSpot.getVehicleType().getSize()));

        for  (ParkingSpot parkingSpot : parkingSpots) {
                if(parkingSpot.isAvailable() && parkingSpot.getVehicleType().getSize()>=vehicleType.getSize()) {
                    return parkingSpot;
                }

        }
        return null;
    }
}
