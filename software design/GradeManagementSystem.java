/**
 * Project: Student Management System
 * Course: Object Oriented Software Design Methods
 * Mode: Individual
 */

// 1. ABSTRACTION: Abstract class cannot be instantiated
abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    // Abstract method to be implemented by subclasses
    public abstract void displayDetails();
}

// 2. INHERITANCE: Student "is a" Person
class Student extends Person {
    // 3. ENCAPSULATION: Private fields with getters/setters
    private String studentId;
    private double marks;
    private String course;

    public Student(String name, String studentId, String course, double marks) {
        super(name); // Calling the parent (Person) constructor
        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
    }

    // Encapsulation: Getter for marks
    public double getMarks() {
        return marks;
    }

    // Logic: Calculate Grade based on marks
    public String calculateGrade() {
        if (marks >= 70) return "A (Excellent)";
        if (marks >= 60) return "B (Good)";
        if (marks >= 50) return "C (Pass)";
        return "F (Fail)";
    }

    // 4. POLYMORPHISM: Overriding the abstract method
    @Override
    public void displayDetails() {
        System.out.println("------- Student Report -------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Full Name  : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Score      : " + marks);
        System.out.println("Final Grade: " + calculateGrade());
        System.out.println("------------------------------");
    }
}

// 5. MAIN APPLICATION CLASS
public class GradeManagementSystem {
    public static void main(String[] args) {
        // Creating student objects
        Student student1 = new Student("Alice Wambui", "BIT/001/2026", "Computer Science", 82.5);
        Student student2 = new Student("John Doe", "BIT/042/2026", "Software Engineering", 58.0);

        // Displaying details (Demonstrating polymorphism)
        student1.displayDetails();
        student2.displayDetails();
    }
}