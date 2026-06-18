import java.util.ArrayList;
import java.util.Scanner;

public class QuizSystem {

    private ArrayList<Question> questions;

    public QuizSystem() {
        questions = new ArrayList<>();
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void startQuiz() {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("\n===== QUIZ STARTED =====");

        for(Question q : questions) {

            q.displayQuestion();

            System.out.print("Enter your answer: ");
            int answer = sc.nextInt();

            if(answer == q.getCorrectAnswer()) {
                score++;
            }
        }

        Result result =
                new Result(questions.size(), score);

        result.displayResult();
    }
}