import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TaskFileHandler.java
 * Handles reading and writing tasks to a text file.
 * Demonstrates: File I/O, Exception Handling
 */
public class TaskFileHandler {

    private static final String FILE_NAME = "tasks.txt";

    /** Saves all tasks to file, overwriting previous content. */
    public void saveAll(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.write(t.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save tasks: " + e.getMessage());
        }
    }

    /** Loads all tasks from file. Returns empty list if file doesn't exist. */
    public List<Task> loadAll() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return tasks;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    tasks.add(Task.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load tasks: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Corrupted task data: " + e.getMessage());
        }

        return tasks;
    }
}
