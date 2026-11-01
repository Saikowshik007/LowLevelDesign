import vehicles.Car;
import vehicles.VehicleType;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        AvailabilityStrategy availabilityStrategy = new SmallestFirstAvailability();
        TicketingStrategy ticketingStrategy = new FlatRateStrategy();
        Map<VehicleType, Integer> spotMap = Map.of(VehicleType.CAR, 5, VehicleType.TRUCK, 3, VehicleType.BIKE,8);
        ParkingLotSystem parkingLotSystem = ParkingLotSystem.getInstance(5, availabilityStrategy, ticketingStrategy, spotMap);

        var spot = parkingLotSystem.parkVehicle(new Car("ABC123"));

        parkingLotSystem.showAvailableParkingSpots();

        System.out.println(parkingLotSystem.unparkVehicle(spot));

        parkingLotSystem.showAvailableParkingSpots();
    }
}