package exam;

import exam.Candidate;

public class Main {

    public static void main(String[] args) {

        Candidate candidate = new Candidate("Alex");
        Exam exam = new Exam(candidate);

        exam.addQuestion(new Question("What is Java?", 5));
        exam.addQuestion(new WrittenQuestion("What is boolean?", 4));
        exam.addQuestion(new WrittenQuestion("What is private?", 3));


        exam.sortQuestionsByScore();

        exam.start();

        System.out.println("Filtered questions with score >= 4:");
        for (Question q : exam.filterQuestionsByMinScore(4)) {
            System.out.println(q);
        }
    }
}
