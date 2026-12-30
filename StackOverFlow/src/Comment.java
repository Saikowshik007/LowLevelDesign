import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class Comment {
    private final UUID commentId = UUID.randomUUID();
    private final String description;
    private final User commentedBy;
}
