import service.StudentService;
import model.Student;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. delete Students");
            System.out.println("4. Update Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // buffer clear

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    Student s = new Student(0, name, email, course, marks);
                    service.addStudent(s);
                    break;

                case 2:
                    service.showAllStudents();
                    break;


                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteStudent(id);
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int newid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    service.updateStudent(newid, newName, newEmail, newCourse, newMarks);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);


                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}