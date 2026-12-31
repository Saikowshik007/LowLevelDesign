import java.time.Instant;
import java.util.UUID;

public class Token {
    private final UUID id = UUID.randomUUID();

    private final Instant expiration = Instant.now().plusSeconds(7*86400);

    public Instant getExpiration() {
        return expiration;
    }
    public UUID getId() {
        return id;
    }
    public boolean isExpired() {
        return this.expiration.isBefore(Instant.now());
    }
}
