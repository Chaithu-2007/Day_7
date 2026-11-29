
import java.util.ArrayList;
import java.util.Scanner;

public class Main9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        ArrayList<Student> students = new ArrayList<>();

        // RETRIEVE STUDENTS FROM MYSQL
        dao.retrieveStudents(students);

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT USING ARRAYLIST =====");

            System.out.println("1. Insert Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Display Students By Department");
            System.out.println("5. Update Student Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Display Total Students");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (age <= 0 || marks < 0 || marks > 100) {
                        System.out.println("Enter valid age and marks");
                        break;
                    }

                    Student s = new Student(
                        id, name, department, age, marks
                    );

                    dao.insertStudent(s);

                    break;

                case 2:

                    dao.displayStudents(students);

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    dao.searchStudent(searchId, students);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    dao.displayByDepartment(dept, students);

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("Marks must be between 0 and 100");
                        break;
                    }

                    dao.updateMarks(updateId, newMarks, students);

                    break;

                case 6:

                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId, students);

                    break;

                case 7:

                    dao.totalStudents(students);

                    break;

                case 8:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice");
            }

        } while (choice != 8);

        sc.close();
    }
}