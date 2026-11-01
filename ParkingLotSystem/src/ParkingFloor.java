import lombok.Getter;
import vehicles.Vehicle;
import vehicles.VehicleType;

import java.time.Instant;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingFloor {
    @Getter
    private final int floorNumber;

    private final List<ParkingSpot> parkingSpots = new ArrayList<>();

    private final AtomicInteger spotIds = new AtomicInteger(0);

    private final AvailabilityStrategy availabilityStrategy;

    private final ReentrantLock lock = new ReentrantLock();

    ParkingFloor(int floorNumber, Map<VehicleType, Integer> spots, AvailabilityStrategy availabilityStrategy) {
        this.floorNumber = floorNumber;
        this.availabilityStrategy = availabilityStrategy;
        for (Map.Entry<VehicleType, Integer> entry : spots.entrySet()) {
            for (int c = 0; c < entry.getValue(); c++) {
                parkingSpots.add(new ParkingSpot(entry.getKey(), spotIds.getAndIncrement(), floorNumber));
            }
        }
    }


    ParkingTicket parkVehicle(Vehicle vehicle) {
        lock.lock();
        try {
            var parkingSpot = availabilityStrategy.getParkingSpot(parkingSpots, vehicle.getVehicleType());
            if (parkingSpot == null) {
                return null;
            }
            return parkingSpot.parkVehicle(vehicle);
        } finally {
            lock.unlock();
        }
    }

    double unparkVehicle(ParkingTicket ticket, TicketingStrategy ticketingStrategy) {
        lock.lock();
        try {
            Objects.requireNonNull(ticket);
            ParkingSpot spot = ticket.parkingSpot();
            if (!parkingSpots.contains(spot)) {
                throw new IllegalArgumentException("Ticket does not belong to this floor");
            }
            spot.validateTicket(ticket);
            Instant exitTime = Instant.now();
            double amount = ticketingStrategy.calculateAmount(
                    ticket.vehicle().getVehicleType(), Duration.between(ticket.entryTime(), exitTime));
            spot.unparkVehicle(ticket);
            return amount;
        }
        finally {
            lock.unlock();
        }
    }

    List<ParkingSpot> getAvailableParkingSpots() {
        List<ParkingSpot> spots;
        try {
            lock.lock();
            spots = parkingSpots.stream().filter(ParkingSpot::isAvailable).toList();
        }
        finally {
            lock.unlock();
        }
        return spots;
    }
}
