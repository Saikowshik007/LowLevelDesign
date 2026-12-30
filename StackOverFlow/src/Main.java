//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Feed feed = new Feed();
    User u = new User("Sai");
    User u2 = new User("Nishu");
    var Q1 =feed.postQuestion("Where abouts", "Hey! How are you doing?", u);
    var a1 = feed.answerQuestion(Q1,u2, "Im good Sai");
    feed.commentQuestion(Q1, u2, "Thanks for asking!");
    feed.commentAnswer(Q1, a1, u, "Glad to hear that!");
    feed.voteQuestion(Q1,u,Direction.POSITIVE);
    feed.voteQuestion(Q1,u2,Direction.POSITIVE);
    feed.voteAnswer(Q1, a1, u, Direction.POSITIVE);
}

