
import java.util.Scanner;

public class Main6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ResultDAO dao = new ResultDAO();

        // Polymorphism
        ResultOperations operations = dao;

        int choice;

        do {

            System.out.println("\n===== STUDENT EXAMINATION MANAGEMENT =====");
            System.out.println("1. Insert Student Result");
            System.out.println("2. Retrieve Result Using Student ID");
            System.out.println("3. Update Examination Marks");
            System.out.println("4. Display Students Scoring Above 80");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Highest Marks");
            System.out.println("7. Delete Student Result");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    StudentResult s = new StudentResult(
                        studentId, name, subject, marks
                    );

                    operations.insertResult(s);

                    break;

                case 2:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    operations.retrieveResult(searchId);

                    break;

                case 3:

                    System.out.print("Enter Result ID: ");
                    int resultId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    operations.updateMarks(resultId, newMarks);

                    break;

                case 4:

                    dao.displayAbove80();

                    break;

                case 5:

                    dao.averageMarks();

                    break;

                case 6:

                    dao.highestMarks();

                    break;

                case 7:

                    System.out.print("Enter Result ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteResult(deleteId);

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