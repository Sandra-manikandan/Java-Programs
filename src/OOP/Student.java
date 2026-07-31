package OOP;
import java.util.*;
public class Student {
    private String studentId;
    private String name;
    private double gpa;

    public Student() {
        this.studentId = "Unknown";
        this.name = "Unknown";
        this.gpa = 0.0;
    }

    // Parameterized Constructor
    public Student(String studentId, String name, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA! Must be between 0.0 and 4.0.");
        }
    }

    public void displayDetails() {
        System.out.println("--- Student Profile ---");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("GPA: " + gpa);
    }

    public static void main(String[] args) {
        Student student1 = new Student("S101", "Alex Rivera", 3.8);

        student1.displayDetails();
    }
}