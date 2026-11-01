import vehicles.Vehicle;
import java.time.Instant;
import java.util.UUID;

public record ParkingTicket(UUID ticketId, Vehicle vehicle, ParkingSpot parkingSpot, Instant entryTime) {
}
