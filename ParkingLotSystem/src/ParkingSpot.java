import lombok.Getter;
import vehicles.Vehicle;
import vehicles.VehicleType;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


public class ParkingSpot {
    @Getter private final VehicleType vehicleType;
    @Getter private final long parkingSpotId;
    @Getter private final int floorLevel;
    private ParkingTicket activeTicket;

    ParkingSpot(VehicleType vehicleType, long parkingSpotId, int floorLevel) {
        this.vehicleType = Objects.requireNonNull(vehicleType);
        this.parkingSpotId = parkingSpotId;
        this.floorLevel = floorLevel;
    }

    ParkingTicket parkVehicle(Vehicle vehicle) {
        // Called while the owning floor's lock is held.
        Objects.requireNonNull(vehicle);
        if (!isAvailable()) {
            return null;
        }
        activeTicket = new ParkingTicket(UUID.randomUUID(), vehicle, this, Instant.now());
        return activeTicket;
    }

    void validateTicket(ParkingTicket ticket) {
        if (activeTicket == null || !activeTicket.equals(ticket)) {
            throw new IllegalStateException("Ticket is not active for this parking spot");
        }
    }

    void unparkVehicle(ParkingTicket ticket) {
        validateTicket(ticket);
        activeTicket = null;
    }

    boolean isAvailable() {
        return activeTicket == null;
    }

}
