/**
 * Student.java
 * Represents a Student entity with encapsulated fields.
 * Demonstrates: Encapsulation, Constructors, Getters/Setters
 */
public class Student {

    // Private fields - encapsulation hides data from outside
    private int id;
    private String name;
    private int age;
    private String course;
    private double gpa;

    // Constructor - used to create a new Student object
    public Student(int id, String name, int age, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.gpa = gpa;
    }

    // Getters - allow reading private fields
    public int getId()       { return id; }
    public String getName()  { return name; }
    public int getAge()      { return age; }
    public String getCourse(){ return course; }
    public double getGpa()   { return gpa; }

    // Setters - allow updating private fields
    public void setName(String name)    { this.name = name; }
    public void setAge(int age)         { this.age = age; }
    public void setCourse(String course){ this.course = course; }
    public void setGpa(double gpa)      { this.gpa = gpa; }

    /**
     * Converts student data to a CSV line for file storage.
     * Format: id,name,age,course,gpa
     */
    public String toFileString() {
        return id + "," + name + "," + age + "," + course + "," + gpa;
    }

    /**
     * Parses a CSV line from file back into a Student object.
     * Static factory method - no need to create an object first.
     */
    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        int id       = Integer.parseInt(parts[0].trim());
        String name  = parts[1].trim();
        int age      = Integer.parseInt(parts[2].trim());
        String course= parts[3].trim();
        double gpa   = Double.parseDouble(parts[4].trim());
        return new Student(id, name, age, course, gpa);
    }

    // toString - used when printing a Student object
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-20s | Age: %d | Course: %-15s | GPA: %.2f",
                id, name, age, course, gpa);
    }
}
