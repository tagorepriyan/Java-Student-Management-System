import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager("students.csv");

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        int id = readInt("Student ID: ");
        String name = readText("Student name: ");
        String course = readText("Course: ");
        String email = readText("Email: ");

        if (manager.addStudent(new Student(id, name, course, email))) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with that ID already exists.");
        }
    }

    private static void viewStudents() {
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student student = manager.findById(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        if (manager.findById(id) == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readText("New name: ");
        String course = readText("New course: ");
        String email = readText("New email: ");
        manager.updateStudent(id, name, course, email);
        System.out.println("Student details updated.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        System.out.println(manager.deleteStudent(id)
                ? "Student deleted successfully."
                : "Student not found.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
