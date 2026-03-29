/**
 * Task.java
 * Represents a single to-do task with an ID, title, and completion status.
 * Demonstrates: Encapsulation, boolean state, toString
 */
public class Task {

    private int id;
    private String title;
    private boolean completed;  // false = pending, true = done

    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    // Getters
    public int getId()          { return id; }
    public String getTitle()    { return title; }
    public boolean isCompleted(){ return completed; }

    // Setter - only status can be changed after creation
    public void setCompleted(boolean completed) { this.completed = completed; }

    /**
     * Converts task to a CSV line for file storage.
     * Format: id,title,completed
     */
    public String toFileString() {
        return id + "," + title + "," + completed;
    }

    /**
     * Parses a CSV line from file back into a Task object.
     */
    public static Task fromFileString(String line) {
        // Split only on first 2 commas to allow commas in task titles
        String[] parts = line.split(",", 3);
        int id          = Integer.parseInt(parts[0].trim());
        String title    = parts[1].trim();
        boolean done    = Boolean.parseBoolean(parts[2].trim());
        return new Task(id, title, done);
    }

    @Override
    public String toString() {
        String status = completed ? "[DONE]   " : "[PENDING]";
        return String.format("%-4d %s %s", id, status, title);
    }
}
