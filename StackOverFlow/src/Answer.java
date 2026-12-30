import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@AllArgsConstructor
@Getter
public class Answer {
    @Getter
    private final UUID answerId = UUID.randomUUID();
    private String description;
    private User answeredBy;
    private final Set<Vote> votes = new HashSet<>();
    private final Map<UUID, Comment> comments = new ConcurrentHashMap<>();

    public Map<UUID, Comment> getComments() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(comments));
    }

    void addComment(Comment comment) {
        comments.put(comment.getCommentId(), comment);
    }

    public Set<Vote> getVotes() {
        return Set.copyOf(votes);
    }

    boolean vote(Direction direction, User user) {
        Vote vote = new Vote(direction, user);
        return votes.add(vote);
    }

}
