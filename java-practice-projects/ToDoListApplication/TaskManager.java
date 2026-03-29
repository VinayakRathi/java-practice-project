import java.util.ArrayList;
import java.util.List;

/**
 * TaskManager.java
 * Business logic for managing tasks: add, view, complete, delete.
 * Demonstrates: ArrayList, auto-increment ID, filtering with streams
 */
public class TaskManager {

    private List<Task> tasks;
    private TaskFileHandler fileHandler;
    private int nextId; // auto-incremented ID for each new task

    public TaskManager() {
        fileHandler = new TaskFileHandler();
        tasks = fileHandler.loadAll();
        // Set nextId to max existing ID + 1 to avoid duplicates after reload
        nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
    }

    // ─── ADD ────────────────────────────────────────────────────────────────

    public void addTask(String title) {
        tasks.add(new Task(nextId++, title, false));
        fileHandler.saveAll(tasks);
        System.out.println("[SUCCESS] Task added.");
    }

    // ─── VIEW ALL ───────────────────────────────────────────────────────────

    public void viewAll() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found. Add one!");
            return;
        }

        long pending   = tasks.stream().filter(t -> !t.isCompleted()).count();
        long completed = tasks.stream().filter(Task::isCompleted).count();

        System.out.println("\n" + "-".repeat(50));
        System.out.printf("%-4s %-10s %s%n", "ID", "Status", "Title");
        System.out.println("-".repeat(50));
        for (Task t : tasks) {
            System.out.println(t);
        }
        System.out.println("-".repeat(50));
        System.out.printf("Total: %d  |  Pending: %d  |  Done: %d%n",
                tasks.size(), pending, completed);
    }

    // ─── MARK COMPLETE ──────────────────────────────────────────────────────

    public void markComplete(int id) {
        Task t = findById(id);
        if (t == null) {
            System.out.println("[NOT FOUND] No task with ID " + id);
            return;
        }
        if (t.isCompleted()) {
            System.out.println("[INFO] Task is already marked as completed.");
            return;
        }
        t.setCompleted(true);
        fileHandler.saveAll(tasks);
        System.out.println("[SUCCESS] Task marked as completed.");
    }

    // ─── DELETE ─────────────────────────────────────────────────────────────

    public void deleteTask(int id) {
        Task t = findById(id);
        if (t == null) {
            System.out.println("[NOT FOUND] No task with ID " + id);
            return;
        }
        tasks.remove(t);
        fileHandler.saveAll(tasks);
        System.out.println("[SUCCESS] Task deleted.");
    }

    // ─── HELPER ─────────────────────────────────────────────────────────────

    private Task findById(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }
}
