public class Main {

    public static void main(String[] args) {

        QuizSystem quiz = new QuizSystem();

        quiz.addQuestion(
                new Question(
                        "What is Java?",
                        new String[]{
                                "Programming Language",
                                "Database",
                                "Browser",
                                "Operating System"
                        },
                        1
                )
        );

        quiz.addQuestion(
                new Question(
                        "Which company developed Java?",
                        new String[]{
                                "Microsoft",
                                "Sun Microsystems",
                                "Google",
                                "Apple"
                        },
                        2
                )
        );

        quiz.addQuestion(
                new Question(
                        "Which keyword creates an object?",
                        new String[]{
                                "make",
                                "create",
                                "new",
                                "class"
                        },
                        3
                )
        );

        quiz.startQuiz();
    }
}