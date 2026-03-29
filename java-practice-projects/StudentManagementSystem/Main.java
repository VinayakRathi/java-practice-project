import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main.java - Entry point for Student Management System
 * Demonstrates: Menu-driven console app, Input validation, Exception handling
 *
 * HOW TO RUN (VS Code):
 *   1. Open the StudentManagementSystem folder
 *   2. Open terminal: Terminal > New Terminal
 *   3. Compile: javac *.java
 *   4. Run:     java Main
 */
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM          ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> manager.viewAll();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("[ERROR] Invalid option. Choose 1-6.");
            }
        }
        scanner.close();
    }

    // ─── MENU ───────────────────────────────────────────────────────────────

    static void printMenu() {
        System.out.println("\n+-------------------------+");
        System.out.println("|  1. Add Student         |");
        System.out.println("|  2. View All Students   |");
        System.out.println("|  3. Search by ID        |");
        System.out.println("|  4. Update Student      |");
        System.out.println("|  5. Delete Student      |");
        System.out.println("|  6. Exit                |");
        System.out.println("+-------------------------+");
    }

    // ─── ACTIONS ────────────────────────────────────────────────────────────

    static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        int id       = readInt("Enter ID: ");
        String name  = readString("Enter Name: ");
        int age      = readInt("Enter Age: ");
        String course= readString("Enter Course: ");
        double gpa   = readDouble("Enter GPA (0.0 - 4.0): ");
        manager.addStudent(id, name, age, course, gpa);
    }

    static void searchStudent() {
        int id = readInt("Enter Student ID to search: ");
        manager.searchById(id);
    }

    static void updateStudent() {
        int id = readInt("Enter Student ID to update: ");
        System.out.println("Enter new details:");
        String name  = readString("New Name: ");
        int age      = readInt("New Age: ");
        String course= readString("New Course: ");
        double gpa   = readDouble("New GPA: ");
        manager.updateStudent(id, name, age, course, gpa);
    }

    static void deleteStudent() {
        int id = readInt("Enter Student ID to delete: ");
        manager.deleteStudent(id);
    }

    // ─── INPUT HELPERS ──────────────────────────────────────────────────────

    /** Reads an integer, keeps asking if input is invalid */
    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline
                return val;
            } catch (InputMismatchException e) {
                System.out.println("[ERROR] Please enter a valid number.");
                scanner.nextLine(); // clear bad input
            }
        }
    }

    /** Reads a double, keeps asking if input is invalid */
    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.println("[ERROR] Please enter a valid decimal number.");
                scanner.nextLine();
            }
        }
    }

    /** Reads a non-empty string */
    static String readString(String prompt) {
        String val = "";
        while (val.trim().isEmpty()) {
            System.out.print(prompt);
            val = scanner.nextLine();
        }
        return val.trim();
    }
}
