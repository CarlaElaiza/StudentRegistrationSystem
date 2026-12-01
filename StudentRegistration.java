
import java.util.ArrayList;

public class StudentRegistration {

    static ArrayList<Student> students = new ArrayList<>();

    static class Student {
        String studentName;
        int age;
        double grade;

        Student(String studentName, int age, double grade) {
            this.studentName = studentName;
            this.age = age;
            this.grade = grade;
        }
    }

    public static void addStudent(String studentName, int age, double grade) {

        if (studentName == null || studentName.trim().isEmpty()) {
            System.out.println("Error: Student name cannot be empty.");
            return;
        }

        if (age <= 0) {
            System.out.println("Error: Age must be greater than zero.");
            return;
        }

        if (grade < 0 || grade > 100) {
            System.out.println("Error: Grade must be between 0 and 100.");
            return;
        }

        for (Student student : students) {
            if (student.studentName.equalsIgnoreCase(studentName.trim())) {
                System.out.println("Error: Student already exists.");
                return;
            }
        }

        students.add(new Student(studentName.trim(), age, grade));
        System.out.println("Student Added!");
    }

    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            System.out.println("Name: " + student.studentName);
            System.out.println("Age: " + student.age);
            System.out.println("Grade: " + student.grade);
            System.out.println("-------------------");
        }
    }

    public static void main(String[] args) {

        addStudent("", -5, 150);
        addStudent("John", 20, 85);
        addStudent("John", 20, 85);
        addStudent("Mary", 19, 90);

        displayStudents();
    }
}
