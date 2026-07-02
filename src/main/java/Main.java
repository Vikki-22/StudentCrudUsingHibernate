import java.util.List;
import java.util.Scanner;

import com.Controller.StudentController;
import com.Entity.Student;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentController controller = new StudentController();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student By Id");
            System.out.println("3. View All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Student By Name");
            System.out.println("7. Count Students");
            System.out.println("8. Exit");

            System.out.print("Enter Choice : ");
            int ch = sc.nextInt();

            switch (ch) {

            case 1:

               
                sc.nextLine();

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Age : ");
                int age = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Address : ");
                String address = sc.nextLine();

                System.out.print("Enter Course : ");
                String course = sc.nextLine();

                Student s = new Student(name, age, address, course);

                controller.saveStudent(s);

                break;

            case 2:

                System.out.print("Enter Id : ");
               int id = sc.nextInt();

                Student st = controller.getStudentById(id);

                System.out.println(st);

                break;

            case 3:

                List<Student> list = controller.getAllStudents();

                for (Student student : list) {
                    System.out.println(student);
                }

                break;

            case 4:

                System.out.print("Enter Id : ");
                id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Name : ");
                name = sc.nextLine();

                System.out.print("Enter Age : ");
                age = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Address : ");
                address = sc.nextLine();

                System.out.print("Enter Course : ");
                course = sc.nextLine();

                Student update = new Student(id, name, age, address, course);

                controller.updateStudent(update);

                break;

            case 5:

                System.out.print("Enter Id : ");
                id = sc.nextInt();

                controller.deleteStudent(id);

                break;

            case 6:

                sc.nextLine();

                System.out.print("Enter Name : ");
                name = sc.nextLine();

                List<Student> search = controller.searchByName(name);

                for (Student student : search) {
                    System.out.println(student);
                }

                break;

            case 7:

                System.out.println("Total Students = " + controller.countStudents());

                break;

            case 8:

                System.out.println("Thank You...");
                System.exit(0);

            default:

                System.out.println("Invalid Choice");

            }

        }

    }
}