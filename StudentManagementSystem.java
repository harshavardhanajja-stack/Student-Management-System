
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            choice = readInt("Enter your choice: ");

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

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1 to 6.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Read integer safely
    static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
            }
        }
    }

    // Validate student name
    static String readName(String message) {

        while (true) {
            System.out.print(message);
            String name = sc.nextLine().trim();

            if (!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
                return name;
            }

            System.out.println("Invalid name! Use letters and spaces only.");
        }
    }

    // Validate student age
    static int readAge() {

        while (true) {
            int age = readInt("Enter Student Age: ");

            if (age >= 1 && age <= 120) {
                return age;
            }

            System.out.println("Age must be between 1 and 120.");
        }
    }

    // Add Student
    static void addStudent() {

        int id = readInt("Enter Student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive!");
            return;
        }

        if (dao.searchStudent(id) != null) {
            System.out.println("Duplicate ID! Student already exists.");
            return;
        }

        String name = readName("Enter Student Name: ");
        int age = readAge();

        Student student = new Student(id, name, age);
        dao.addStudent(student);
    }

    // View Students
    static void viewStudents() {

        ArrayList<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n===== STUDENT DETAILS =====");

        for (Student student : students) {
            student.displayDetails();
            System.out.println("---------------------------");
        }
    }

    // Search Student
    static void searchStudent() {

        int id = readInt("Enter Student ID to search: ");

        Student student = dao.searchStudent(id);

        if (student != null) {
            System.out.println("Student found!");
            student.displayDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    static void updateStudent() {

        int id = readInt("Enter Student ID to update: ");

        Student student = dao.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Enter new student details:");

        String name = readName("Enter New Name: ");
        int age = readAge();

        dao.updateStudent(id, name, age);
    }

    // Delete Student
    static void deleteStudent() {

        int id = readInt("Enter Student ID to delete: ");

        Student student = dao.searchStudent(id);

        if (student != null) {
            dao.deleteStudent(id);
        } else {
            System.out.println("Student not found!");
        }
    }
}

