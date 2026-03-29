import java.util.ArrayList;
import java.util.List;

/**
 * StudentManager.java
 * Contains all business logic: add, view, search, update, delete.
 * Demonstrates: ArrayList, OOP methods, Single Responsibility Principle
 */
public class StudentManager {

    // ArrayList stores all students in memory during the session
    private List<Student> students;
    private StudentFileHandler fileHandler;

    public StudentManager() {
        fileHandler = new StudentFileHandler();
        // Load existing students from file when the app starts
        students = fileHandler.loadAll();
    }

    // ─── ADD ────────────────────────────────────────────────────────────────

    public void addStudent(int id, String name, int age, String course, double gpa) {
        // Check for duplicate ID before adding
        if (findById(id) != null) {
            System.out.println("[ERROR] A student with ID " + id + " already exists.");
            return;
        }
        students.add(new Student(id, name, age, course, gpa));
        fileHandler.saveAll(students); // persist to file immediately
        System.out.println("[SUCCESS] Student added successfully.");
    }

    // ─── VIEW ALL ───────────────────────────────────────────────────────────

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n" + "-".repeat(80));
        System.out.printf("%-5s %-20s %-5s %-15s %-5s%n", "ID", "Name", "Age", "Course", "GPA");
        System.out.println("-".repeat(80));
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("-".repeat(80));
        System.out.println("Total students: " + students.size());
    }

    // ─── SEARCH ─────────────────────────────────────────────────────────────

    public void searchById(int id) {
        Student s = findById(id);
        if (s != null) {
            System.out.println("\nStudent found:");
            System.out.println(s);
        } else {
            System.out.println("[NOT FOUND] No student with ID " + id);
        }
    }

    // ─── UPDATE ─────────────────────────────────────────────────────────────

    public void updateStudent(int id, String name, int age, String course, double gpa) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("[NOT FOUND] No student with ID " + id);
            return;
        }
        s.setName(name);
        s.setAge(age);
        s.setCourse(course);
        s.setGpa(gpa);
        fileHandler.saveAll(students);
        System.out.println("[SUCCESS] Student updated successfully.");
    }

    // ─── DELETE ─────────────────────────────────────────────────────────────

    public void deleteStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("[NOT FOUND] No student with ID " + id);
            return;
        }
        students.remove(s);
        fileHandler.saveAll(students);
        System.out.println("[SUCCESS] Student deleted successfully.");
    }

    // ─── HELPER ─────────────────────────────────────────────────────────────

    /**
     * Searches the list for a student by ID.
     * Returns null if not found (caller must handle null check).
     */
    private Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }
}
