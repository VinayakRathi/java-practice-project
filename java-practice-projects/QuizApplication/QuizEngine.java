import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * QuizEngine.java
 * Runs the quiz: displays questions, tracks score, shows timer, prints results.
 * Demonstrates: List iteration, Timer using System.currentTimeMillis(), Score logic
 */
public class QuizEngine {

    private List<Question> questions;
    private Scanner scanner;
    private int score;
    private int totalQuestions;

    // Timer: stores start time in milliseconds
    private long startTime;

    public QuizEngine(List<Question> questions, Scanner scanner) {
        this.questions = questions;
        this.scanner = scanner;
        this.score = 0;
        this.totalQuestions = questions.size();
    }

    /**
     * Starts and runs the full quiz session.
     */
    public void start() {
        if (questions.isEmpty()) {
            System.out.println("[ERROR] No questions available.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("         QUIZ IS STARTING!             ");
        System.out.println("========================================");
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("Answer with 1 (A), 2 (B), 3 (C), or 4 (D)");
        System.out.println("Press ENTER to begin...");
        scanner.nextLine();

        // Record start time for the timer
        startTime = System.currentTimeMillis();

        // Loop through each question
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            q.display(i + 1);

            int answer = readAnswer();

            if (q.isCorrect(answer)) {
                System.out.println("   [CORRECT]");
                score++;
            } else {
                char correctLabel = (char) ('A' + q.getCorrectOption() - 1);
                System.out.println("   [WRONG] Correct answer: " + correctLabel
                        + ". " + q.getOptions()[q.getCorrectOption() - 1]);
            }
        }

        // Calculate elapsed time in seconds
        long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;

        showResults(elapsedSeconds);
    }

    /**
     * Displays the final score, percentage, grade, and time taken.
     */
    private void showResults(long seconds) {
        double percentage = ((double) score / totalQuestions) * 100;
        String grade = getGrade(percentage);

        System.out.println("\n========================================");
        System.out.println("             QUIZ RESULTS              ");
        System.out.println("========================================");
        System.out.printf("  Score     : %d / %d%n", score, totalQuestions);
        System.out.printf("  Percentage: %.1f%%%n", percentage);
        System.out.printf("  Grade     : %s%n", grade);
        System.out.printf("  Time Taken: %d min %d sec%n", seconds / 60, seconds % 60);
        System.out.println("========================================");
    }

    /**
     * Returns a letter grade based on percentage.
     */
    private String getGrade(double percentage) {
        if (percentage >= 90) return "A - Excellent!";
        if (percentage >= 75) return "B - Good";
        if (percentage >= 60) return "C - Average";
        if (percentage >= 40) return "D - Below Average";
        return "F - Fail";
    }

    /**
     * Reads a valid answer (1-4) from the user.
     */
    private int readAnswer() {
        while (true) {
            try {
                System.out.print("   Your answer (1-4): ");
                int ans = scanner.nextInt();
                scanner.nextLine();
                if (ans >= 1 && ans <= 4) return ans;
                System.out.println("   [ERROR] Enter a number between 1 and 4.");
            } catch (InputMismatchException e) {
                System.out.println("   [ERROR] Invalid input. Enter 1, 2, 3, or 4.");
                scanner.nextLine();
            }
        }
    }
}
