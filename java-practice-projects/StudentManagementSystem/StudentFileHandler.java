import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentFileHandler.java
 * Handles all file read/write operations for student data.
 * Demonstrates: File I/O, Exception Handling, Separation of Concerns
 */
public class StudentFileHandler {

    private static final String FILE_NAME = "students.txt";

    /**
     * Saves the entire list of students to the file.
     * Overwrites the file each time (simple approach for beginners).
     */
    public void saveAll(List<Student> students) {
        // try-with-resources automatically closes the writer
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine(); // write each student on a new line
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save students: " + e.getMessage());
        }
    }

    /**
     * Loads all students from the file into a list.
     * Returns an empty list if the file doesn't exist yet.
     */
    public List<Student> loadAll() {
        List<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        // If file doesn't exist yet, return empty list (first run)
        if (!file.exists()) return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not load students: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Corrupted data in file: " + e.getMessage());
        }

        return students;
    }
}
