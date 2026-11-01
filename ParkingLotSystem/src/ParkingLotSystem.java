import vehicles.Vehicle;
import vehicles.VehicleType;

import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

public class ParkingLotSystem {
    private final ArrayList<ParkingFloor> parkingFloors;
    private final AvailabilityStrategy availabilityStrategy;
    private final TicketingStrategy ticketingStrategy;
    private final Map<VehicleType, Integer> spotMap;
    private static  ParkingLotSystem instance;
    private ParkingLotSystem(int floors, AvailabilityStrategy availabilityStrategy, TicketingStrategy ticketingStrategy, Map<VehicleType, Integer> spotMap) {
        this.parkingFloors = new ArrayList<>(floors);
        this.availabilityStrategy = availabilityStrategy;
        this.ticketingStrategy = ticketingStrategy;
        this.spotMap = spotMap;
        for(int i =0; i< floors; i++) {
            parkingFloors.add(new ParkingFloor(i, spotMap, availabilityStrategy));
        }
    }

    public static synchronized ParkingLotSystem getInstance(int floors, AvailabilityStrategy availabilityStrategy, TicketingStrategy ticketingStrategy, Map<VehicleType, Integer> spotMap) {
        if (instance == null) {
            instance = new ParkingLotSystem(floors, availabilityStrategy, ticketingStrategy, spotMap);
        }
        return instance;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor parkingFloor : parkingFloors) {
            var parkingSpot = parkingFloor.parkVehicle(vehicle);
            if (parkingSpot != null) {
                return parkingSpot;
            }
        }
        throw new IllegalArgumentException("No parking spot found for vehicle " + vehicle);
    }

    public double unparkVehicle(ParkingTicket ticket) {
        Objects.requireNonNull(ticket);
        Objects.requireNonNull(ticket.parkingSpot());
        var floor = ticket.parkingSpot().getFloorLevel();
        if (floor < 0 || floor >= parkingFloors.size()) {
            throw new IllegalArgumentException("Ticket does not belong to this parking lot");
        }
        return parkingFloors.get(floor).unparkVehicle(ticket, ticketingStrategy);

    }

    public void showAvailableParkingSpots() {
        for (ParkingFloor parkingFloor : parkingFloors) {
            for (var spot : parkingFloor.getAvailableParkingSpots()) {
                System.out.println(String.format("Parking spot Id: %s is on floor level %s is available", spot.getParkingSpotId(), parkingFloor.getFloorNumber()));
            }

        }
    }

}
