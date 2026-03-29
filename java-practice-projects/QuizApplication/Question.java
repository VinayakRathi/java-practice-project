/**
 * Question.java
 * Represents a single quiz question with 4 options and a correct answer.
 * Demonstrates: Encapsulation, Array usage, toString
 */
public class Question {

    private String questionText;
    private String[] options;      // Array of 4 choices: A, B, C, D
    private int correctOption;     // 1-based index: 1=A, 2=B, 3=C, 4=D

    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    // Getters
    public String getQuestionText()  { return questionText; }
    public String[] getOptions()     { return options; }
    public int getCorrectOption()    { return correctOption; }

    /**
     * Checks if the user's answer (1-4) is correct.
     */
    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctOption;
    }

    /**
     * Converts question to a file-storable string.
     * Format: questionText|optA|optB|optC|optD|correctOption
     */
    public String toFileString() {
        return questionText + "|" + options[0] + "|" + options[1] + "|"
                + options[2] + "|" + options[3] + "|" + correctOption;
    }

    /**
     * Parses a line from the questions file into a Question object.
     */
    public static Question fromFileString(String line) {
        String[] parts = line.split("\\|");
        String text = parts[0].trim();
        String[] opts = { parts[1].trim(), parts[2].trim(), parts[3].trim(), parts[4].trim() };
        int correct = Integer.parseInt(parts[5].trim());
        return new Question(text, opts, correct);
    }

    /**
     * Displays the question and its options in a formatted way.
     */
    public void display(int questionNumber) {
        System.out.println("\nQ" + questionNumber + ". " + questionText);
        System.out.println("   A. " + options[0]);
        System.out.println("   B. " + options[1]);
        System.out.println("   C. " + options[2]);
        System.out.println("   D. " + options[3]);
    }
}
