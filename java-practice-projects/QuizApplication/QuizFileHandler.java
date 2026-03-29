import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * QuizFileHandler.java
 * Loads questions from file and seeds default questions if file is missing.
 * Demonstrates: File I/O, Default data seeding
 */
public class QuizFileHandler {

    private static final String FILE_NAME = "questions.txt";

    /**
     * Loads questions from file.
     * If the file doesn't exist, creates it with sample questions first.
     */
    public List<Question> loadQuestions() {
        File file = new File(FILE_NAME);

        // Seed default questions on first run
        if (!file.exists()) {
            seedDefaultQuestions();
        }

        List<Question> questions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    questions.add(Question.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load questions: " + e.getMessage());
        }

        return questions;
    }

    /**
     * Writes default sample questions to the file.
     * This runs only once when the app is launched for the first time.
     */
    private void seedDefaultQuestions() {
        String[] defaults = {
            "What is the size of an int in Java?|2 bytes|4 bytes|8 bytes|16 bytes|2",
            "Which keyword is used to inherit a class in Java?|implements|extends|inherits|super|2",
            "What does OOP stand for?|Object Oriented Programming|Open Object Protocol|Ordered Object Process|None|1",
            "Which collection allows duplicate elements?|HashSet|TreeSet|ArrayList|HashMap|3",
            "What is the default value of a boolean in Java?|true|false|null|0|2",
            "Which method is the entry point of a Java program?|start()|run()|init()|main()|4",
            "What does JVM stand for?|Java Virtual Machine|Java Variable Method|Java Verified Module|None|1",
            "Which loop is guaranteed to execute at least once?|for|while|do-while|foreach|3",
            "What is encapsulation?|Hiding data using access modifiers|Inheriting a class|Overloading methods|None|1",
            "Which data type stores true/false values?|int|char|boolean|String|3"
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String q : defaults) {
                writer.write(q);
                writer.newLine();
            }
            System.out.println("[INFO] Default questions loaded from file.");
        } catch (IOException e) {
            System.out.println("[ERROR] Could not create questions file: " + e.getMessage());
        }
    }
}
