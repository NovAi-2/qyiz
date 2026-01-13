package exam;

public class WrittenQuestion extends Question {

    public WrittenQuestion(String text, int score) {
        super(text, score);
    }

    @Override
    public void ask() {
        System.out.println(getText() + " ( your answer )");
    }

    @Override
    public String toString() {
        return "WrittenQuestion{text='" + getText() + "', score=" + getScore() + "}";
    }
}