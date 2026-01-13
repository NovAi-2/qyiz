
package exam;

import java.util.Objects;

public class Question {

    private String text;
    private int score;

    public Question(String text, int score) {
        this.text = text;
        this.score = score;
    }

    public String getText() {
        return text;
    }

    public int getScore() {
        return score;
    }


    public void ask() {
        System.out.println(getText() + " (answer required)");
    }

    @Override
    public String toString() {
        return "Question{text='" + text + "', score=" + score + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Question)) return false;
        Question q = (Question) o;
        return score == q.score && text.equals(q.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, score);
    }
}
