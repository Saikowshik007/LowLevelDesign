import lombok.Getter;

import java.util.*;

@Getter
public class User {
    private final String username;

    private final UUID userId = UUID.randomUUID();

    private long reputation;

    public User(String username) {
        this.username = username;
        this.reputation = 0;
    }

    void updateReputation(Direction direction, int points) {
        switch (direction){
            case POSITIVE ->  reputation = reputation + points;
            case NEGATIVE ->  reputation = reputation - points;
        }
    }
}
