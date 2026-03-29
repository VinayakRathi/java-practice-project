import java.util.List;
import java.util.Scanner;

/**
 * Main.java - Entry point for Quiz Application
 *
 * HOW TO RUN (VS Code):
 *   1. Open the QuizApplication folder
 *   2. Open terminal: Terminal > New Terminal
 *   3. Compile: javac *.java
 *   4. Run:     java Main
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("        JAVA QUIZ APPLICATION          ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Start Quiz");
            System.out.println("2. Exit");
            System.out.print("Choose: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> {
                    // Load questions from file
                    QuizFileHandler fileHandler = new QuizFileHandler();
                    List<Question> questions = fileHandler.loadQuestions();

                    // Start the quiz engine
                    QuizEngine engine = new QuizEngine(questions, scanner);
                    engine.start();
                }
                case "2" -> {
                    System.out.println("Thanks for playing. Goodbye!");
                    running = false;
                }
                default -> System.out.println("[ERROR] Enter 1 or 2.");
            }
        }

        scanner.close();
    }
}
