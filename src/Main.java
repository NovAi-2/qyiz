public class Main {

    static class Question {
        String text;
        int score;

        Question(String text, int score) {
            this.text = text;
            this.score = score;
        }
    }

    static class Candidate {
        String name;
        int totalScore;

        Candidate(String name) {
            this.name = name;
            this.totalScore = 0;
        }
    }
    static class Exam {
        Question q1;
        Question q2;
        Candidate candidate;

        Exam(Question q1, Question q2, Candidate candidate) {
            this.q1 = q1;
            this.q2 = q2;
            this.candidate = candidate;
        }

        void start() {
            System.out.println("Candidate: " + candidate.name);
            System.out.println("Question 1: " + q1.text);
            System.out.println("Question 2: " + q2.text);

            candidate.totalScore = q1.score + q2.score;

            System.out.println("Total score: " + candidate.totalScore);
        }
    }

    public static void main(String[] args) {

        Question q1 = new Question("What is Java?", 5);
        Question q2 = new Question("What is OOP?", 5);

        Candidate c = new Candidate("Alex");

        Exam exam = new Exam(q1, q2, c);
        exam.start();

        if (q1.score == q2.score) {
            System.out.println("Questions have equal score");
        } else {
            System.out.println("Questions have different score");
        }
    }
}
