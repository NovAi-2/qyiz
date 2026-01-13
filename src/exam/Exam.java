package exam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Exam {

    private List<Question> questions;
    private Candidate candidate;

    public Exam(Candidate candidate) {
        this.candidate = candidate;
        this.questions = new ArrayList<>();
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void start() {
        System.out.println("Candidate: " + candidate.getName());
        int total = 0;
        for (Question q : questions) {
            q.ask(); // полиморфизм — вызов метода ask() для Question или OpenQuestion
            total += q.getScore();
        }
        candidate.setTotalScore(total);
        System.out.println("Total score: " + candidate.getTotalScore());
    }

    public void sortQuestionsByScore() {
        questions.sort(Comparator.comparingInt(Question::getScore));
    }

    public List<Question> filterQuestionsByMinScore(int minScore) {
        List<Question> filtered = new ArrayList<>();
        for (Question q : questions) {
            if (q.getScore() >= minScore) filtered.add(q);
        }
        return filtered;
    }
}
