

import java.util.HashMap;
import java.util.Scanner;

public class Main10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO1 dao = new EmployeeDAO1();

        HashMap<Integer, Employee1> employees = new HashMap<>();

        dao.retrieveEmployees(employees);

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");

            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Check Employee ID");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Remove Employee");
            System.out.println("7. Display Employees By Department");
            System.out.println("8. Display Total Employees");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    if (salary < 0) {
                        System.out.println("Salary cannot be negative");
                        break;
                    }

                    Employee1 e = new Employee1(id, name, department, salary);

                    dao.insertEmployee(e, employees);

                    break;

                case 2:

                    dao.displayEmployees(employees);

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId, employees);

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int checkId = sc.nextInt();

                    dao.checkEmployee(checkId, employees);

                    break;

                case 5:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    if (newSalary < 0) {
                        System.out.println("Salary cannot be negative");
                        break;
                    }

                    dao.updateSalary(updateId, newSalary, employees);

                    break;

                case 6:

                    System.out.print("Enter Employee ID: ");
                    int deleteId = sc.nextInt();

                    dao.removeEmployee(deleteId, employees);

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    dao.displayByDepartment(dept, employees);

                    break;

                case 8:

                    System.out.println("Total Employees: " + employees.size());

                    break;

                case 9:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice");
            }

        } while (choice != 9);

        sc.close();
    }
}
