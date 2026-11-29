

import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO4 dao = new StudentDAO4();

        LinkedHashSet<String> names = dao.getStudentNames();

        int choice;

        do {
            System.out.println("\n===== STUDENT NAME MANAGEMENT =====");
            System.out.println("1. Display Student Names");
            System.out.println("2. Search Student Name");
            System.out.println("3. Add Student Name");
            System.out.println("4. Remove Student Name");
            System.out.println("5. Display Unique Student Count");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nStudent Names:");

                    for (String name : names) {
                        System.out.println(name);
                    }
                    break;

                case 2:
                    System.out.print("Enter student name to search: ");
                    String search = sc.nextLine();

                    if (names.contains(search)) {
                        System.out.println("Student found!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String addName = sc.nextLine();

                    System.out.print("Enter department: ");
                    String department = sc.nextLine();

                    if (names.add(addName)) {
                        dao.insertStudent(addName, department);
                    } else {
                        System.out.println("Duplicate name! Student already exists.");
                    }
                    break;

                case 4:
                    System.out.print("Enter student name to remove: ");
                    String removeName = sc.nextLine();

                    if (names.remove(removeName)) {
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student name not found!");
                    }
                    break;

                case 5:
                    System.out.println("Total Unique Student Names: " + names.size());
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}