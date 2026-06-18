public class Result {

    private int totalQuestions;
    private int correctAnswers;

    public Result(int totalQuestions, int correctAnswers) {
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
    }

    public void displayResult() {

        double percentage =
                ((double) correctAnswers / totalQuestions) * 100;

        System.out.println("\n===== RESULT =====");
        System.out.println("Score: "
                + correctAnswers + "/" + totalQuestions);

        System.out.println("Percentage: "
                + percentage + "%");

        if(percentage >= 80)
            System.out.println("Performance: Excellent");
        else if(percentage >= 60)
            System.out.println("Performance: Good");
        else if(percentage >= 40)
            System.out.println("Performance: Average");
        else
            System.out.println("Performance: Needs Improvement");
    }
}