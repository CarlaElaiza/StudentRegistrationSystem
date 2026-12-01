
import java.util.ArrayList;
import java.util.Scanner;

public class StudentRegistration {

    // Stores all registered student records.
    private static final ArrayList<Student> students = new ArrayList<>();

    /**
     * Represents one student and their information.
     */
    static class Student {
        private final String name;
        private final int age;
        private final double grade;

        /**
         * Creates a student record.
         */
        Student(String name, int age, double grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        /**
         * Returns the student's information as a formatted String.
         */
        @Override
        public String toString() {
            return "Name: " + name
                    + "\nAge: " + age
                    + "\nGrade: " + grade;
        }
    }

    /**
     * Registers a student after validating their information.
     */
    public static void registerStudent(String name, int age, double grade) {

        // Validate the student's name.
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Student name cannot be empty.");
            return;
        }

        String cleanName = name.trim();

        // Reject control characters in the name.
        for (int i = 0; i < cleanName.length(); i++) {
            if (Character.isISOControl(cleanName.charAt(i))) {
                System.out.println("Error: Student name contains invalid characters.");
                return;
            }
        }

        // Validate the student's age.
        if (age < 1 || age > 120) {
            System.out.println("Error: Age must be between 1 and 120.");
            return;
        }

        // Validate the student's grade.
        if (grade < 0 || grade > 100) {
            System.out.println("Error: Grade must be between 0 and 100.");
            return;
        }

        // Check for duplicate student names.
        for (Student student : students) {
            if (student.name.equalsIgnoreCase(cleanName)) {
                System.out.println("Error: Student is already registered.");
                return;
            }
        }

        // Save the complete student record.
        students.add(new Student(cleanName, age, grade));

        System.out.println("Student successfully registered!");
    }

    /**
     * Displays all registered students.
     */
    public static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n--- Registered Students ---");

        for (Student student : students) {
            System.out.println(student);
            System.out.println("---------------------------");
        }
    }

    /**
     * Runs the student registration system.
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Registration System ===");
            System.out.println("1. Register Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    try {
                        System.out.print("Enter student age: ");
                        int age = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter student grade: ");
                        double grade = Double.parseDouble(scanner.nextLine());

                        registerStudent(name, age, grade);

                    } catch (NumberFormatException e) {
                        System.out.println("Error: Please enter valid numeric values.");
                    }
                    break;

                case "2":
                    displayAllStudents();
                    break;

                case "3":
                    running = false;
                    System.out.println("Exiting Student Registration System.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}
