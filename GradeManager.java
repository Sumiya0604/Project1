import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. View Summary Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGrade();
                    break;
                case 3:
                    displayReport();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 0);
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        students.add(new Student(name));
        System.out.println("Student added successfully.");
    }

    private static Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    private static void addGrade() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter grade (0-100): ");
        int grade = scanner.nextInt();
        scanner.nextLine();

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade.");
            return;
        }

        student.addGrade(grade);
        System.out.println("Grade added.");
    }

    private static void displayReport() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n===== SUMMARY REPORT =====");

        // CLASS statistics variables
        double total = 0;
        int count = 0;
        int classHighest = Integer.MIN_VALUE;
        int classLowest = Integer.MAX_VALUE;

        for (Student s : students) {

            System.out.println("\nStudent: " + s.getName());
            System.out.print("Grades: ");

            if (s.getGrades().isEmpty()) {
                System.out.println("No grades");
                continue;
            }

            for (int g : s.getGrades()) {

                // Print grade + letter
                System.out.print(g + "(" + s.getLetterGrade(g) + ") ");

                // Class calculations
                total += g;
                count++;

                if (g > classHighest) {
                    classHighest = g;
                }

                if (g < classLowest) {
                    classLowest = g;
                }
            }

            System.out.println();
        }

        // CLASS statistics at bottom
        if (count > 0) {
            System.out.println("\n===== CLASS STATISTICS =====");
            System.out.printf("Class Average: %.2f%n", total / count);
            System.out.println("Class Highest: " + classHighest);
            System.out.println("Class Lowest : " + classLowest);
        }
    }
}