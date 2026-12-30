import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class Feed {
    private final Map<UUID,Question> questions = new ConcurrentHashMap<>();


    public synchronized UUID  postQuestion(String title, String question, User user) {
            Question q = new Question(title, question, user);
            questions.put(q.getQuestionId(), q);
            user.updateReputation(Direction.POSITIVE,1);
            return q.getQuestionId();

    }

    public synchronized UUID answerQuestion(UUID qid, User user, String description) {
            Question q = questions.get(qid);
            if (q != null) {
                Answer answer = new Answer(description, user);
                q.addAnswer(answer);
                user.updateReputation(Direction.POSITIVE,1);
                return answer.getAnswerId();
            }
        return null;
    }

    public synchronized UUID commentQuestion(UUID qid, User user, String description) {

            Question q = questions.get(qid);
            if (q != null) {
                Comment comment = new Comment(description, user);
                q.addComment(comment);
                return comment.getCommentId();
            }
        return null;
    }

    public synchronized UUID commentAnswer(UUID qid, UUID answerId, User user, String description) {
            Question q = questions.get(qid);
            if (q != null) {
                Answer answer = q.getAnswer(answerId);
                if (answer != null) {
                    Comment comment = new Comment(description, user);
                    answer.addComment(comment);
                    return comment.getCommentId();
                }
            }
        return null;
    }

    public synchronized List<Question> searchQuestion(String keywords) {
        Map<UUID,Double> temp = new HashMap<>();
            for (Question question : questions.values()){
                temp.put(question.getQuestionId(),question.calculateSimilarity(keywords));
            }
            return temp.entrySet().stream()
                    .filter(e -> e.getValue() > 0)
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .limit(5)
                    .map(entry -> questions.get(entry.getKey()))
                    .toList();
    }

    public synchronized UUID UpdateTags(UUID qid, List<Tag> tags) {
            Question q = questions.get(qid);
            if (q != null) {
                return q.updateTags(tags);
            }
        return null;
    }

    public synchronized void voteQuestion(UUID qid, User user, Direction  direction) {
            Question q = questions.get(qid);
            if (q != null) {
               if (q.vote(direction, user))
                    q.getPostedBy().updateReputation(direction,1);
                }
        }

    public synchronized void voteAnswer(UUID qid, UUID answerId, User user, Direction  direction) {
            Question q = questions.get(qid);
            if (q != null) {
                var answer = q.getAnswer(answerId);
                if (answer != null) {
                    if (answer.vote(direction, user))
                        answer.getAnsweredBy().updateReputation(direction,1);
                }
            }
        }

}
