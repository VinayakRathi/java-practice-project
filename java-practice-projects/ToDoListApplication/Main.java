import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main.java - Entry point for To-Do List Application
 *
 * HOW TO RUN (VS Code):
 *   1. Open the ToDoListApplication folder
 *   2. Open terminal: Terminal > New Terminal
 *   3. Compile: javac *.java
 *   4. Run:     java Main
 */
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static TaskManager manager = new TaskManager();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       TO-DO LIST APPLICATION          ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> manager.viewAll();
                case 3 -> markComplete();
                case 4 -> deleteTask();
                case 5 -> {
                    System.out.println("Goodbye! Stay productive.");
                    running = false;
                }
                default -> System.out.println("[ERROR] Invalid option. Choose 1-5.");
            }
        }
        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n+------------------------------+");
        System.out.println("|  1. Add Task                 |");
        System.out.println("|  2. View All Tasks           |");
        System.out.println("|  3. Mark Task as Completed   |");
        System.out.println("|  4. Delete Task              |");
        System.out.println("|  5. Exit                     |");
        System.out.println("+------------------------------+");
    }

    static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("[ERROR] Task title cannot be empty.");
            return;
        }
        manager.addTask(title);
    }

    static void markComplete() {
        int id = readInt("Enter Task ID to mark complete: ");
        manager.markComplete(id);
    }

    static void deleteTask() {
        int id = readInt("Enter Task ID to delete: ");
        manager.deleteTask(id);
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.println("[ERROR] Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }
}
