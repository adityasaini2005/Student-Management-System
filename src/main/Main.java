// Main menu-driven program
// Handles user input and calls service methods
package main;

import java.util.Scanner;
import service.StudentService;
import model.Student;
import util.DBConnection;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        // 🔥 Initialize DB (IMPORTANT)
        DBConnection.initializeDatabase();

        // Optional: load cache if you added it later
        // service.loadStudents();

        while (true) {
            try {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        // 🔥 Input validation for age
                        int age;
                        while (true) {
                            try {
                                System.out.print("Enter Age: ");
                                age = Integer.parseInt(sc.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println("Invalid age! Enter a number.");
                            }
                        }

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        service.addStudent(new Student(id, name, age, course));
                        break;

                    case 2:
                        service.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());

                        Student s = service.searchStudent(searchId);

                        if (s != null) s.display();
                        else System.out.println("Student not found.");
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter new Name: ");
                        String newName = sc.nextLine();

                        int newAge;
                        while (true) {
                            try {
                                System.out.print("Enter new Age: ");
                                newAge = Integer.parseInt(sc.nextLine());
                                break;
                            } catch (Exception e) {
                                System.out.println("Invalid age! Enter a number.");
                            }
                        }

                        System.out.print("Enter new Course: ");
                        String newCourse = sc.nextLine();

                        service.updateStudent(updateId, newName, newAge, newCourse);
                        break;

                    case 5:
                        System.out.print("Enter ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine());

                        service.deleteStudent(deleteId);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
            }
        }
    }
}