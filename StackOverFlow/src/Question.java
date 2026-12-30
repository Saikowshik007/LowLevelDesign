import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Question {
    private final UUID questionId = UUID.randomUUID();

    private String title;

    private String question;

    private Map<UUID, Answer> answers;

    private final Map<UUID, Comment> comments = new LinkedHashMap<>();

    private User postedBy;

    private Set<Vote> votes;

    private Set<Tag> tagList;

    private Map<String, Integer> trie;

    public Question(String title, String question, User postedBy) {
        this.title = title;
        this.question = question;
        this.answers = new ConcurrentHashMap<>();
        this.votes = new HashSet<>();
        this.postedBy = postedBy;
        this.tagList = new HashSet<>();
        this.trie = new ConcurrentHashMap<>();
        calculateTrie();
    }

    void calculateTrie() {
        trie.clear();
        countKeywords(title);
        countKeywords(question);
        countKeywords(postedBy.getUsername());
        for (Tag tag : tagList) {
            countKeywords(tag.getTag());
        }
    }

    void countKeywords(String s) {
        for (String val : s.split(" ")) {
            int currentVal = trie.getOrDefault(val, 0);
            trie.put(val, currentVal + 1);
        }
    }

    Double calculateSimilarity(String keywords) {
        Double similarity = 0.0;
        Set<String> keys = Arrays.stream(keywords.split(" ")).collect(Collectors.toSet());
        for (String val : keys) {
            similarity += trie.getOrDefault(val, 0);
        }
        return similarity / trie.size();
    }

    UUID updateTags(List<Tag> tags) {
        this.getTagList().addAll(tags);
        calculateTrie();
        return questionId;
    }

    private Set<Tag> getTagList() {
        return this.tagList;
    }

    boolean vote(Direction direction, User user) {
        Vote vote = new Vote(direction, user);
        return votes.add(vote);
    }

    UUID getQuestionId() {
        return questionId;
    }

    Map<UUID, Answer> getAnswers() {
        return Map.copyOf(answers);
    }

    Answer getAnswer(UUID answerId) {
        return answers.get(answerId);
    }

    User getPostedBy() {
        return postedBy;
    }

    void addAnswer(Answer answer) {
        answers.put(answer.getAnswerId(), answer);
    }

    Map<UUID, Comment> getComments() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(comments));
    }

    void addComment(Comment comment) {
        comments.put(comment.getCommentId(), comment);
    }
}
