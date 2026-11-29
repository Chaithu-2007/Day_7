
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class Main15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO6 dao = new EmployeeDAO6();

        ArrayList<Employee6> employees = dao.getEmployees();

        TreeMap<Integer, Double> salaryMap = new TreeMap<>();

        for (Employee6 e : employees) {
            salaryMap.put(e.getEmployeeId(), e.getSalary());
        }

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE SALARY RANKING =====");
            System.out.println("1. Display All Employee Salaries");
            System.out.println("2. Search Employee Salary");
            System.out.println("3. Display Highest Salary");
            System.out.println("4. Display Lowest Salary");
            System.out.println("5. Calculate Average Salary");
            System.out.println("6. Display Employees Above 50000");
            System.out.println("7. Update Employee Salary");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nEmployee ID\tSalary");

                    for (Integer id : salaryMap.keySet()) {
                        System.out.println(id + "\t\t" + salaryMap.get(id));
                    }

                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    if (salaryMap.containsKey(searchId)) {
                        System.out.println("Employee Salary: ₹" + salaryMap.get(searchId));
                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;

                case 3:

                    if (!salaryMap.isEmpty()) {
                        double highest = Double.MIN_VALUE;

                        for (double salary : salaryMap.values()) {
                            if (salary > highest) {
                                highest = salary;
                            }
                        }

                        System.out.println("Highest Salary: ₹" + highest);
                    } else {
                        System.out.println("No employee records found!");
                    }

                    break;

                case 4:

                    if (!salaryMap.isEmpty()) {
                        double lowest = Double.MAX_VALUE;

                        for (double salary : salaryMap.values()) {
                            if (salary < lowest) {
                                lowest = salary;
                            }
                        }

                        System.out.println("Lowest Salary: ₹" + lowest);
                    } else {
                        System.out.println("No employee records found!");
                    }

                    break;

                case 5:

                    if (!salaryMap.isEmpty()) {
                        double total = 0;

                        for (double salary : salaryMap.values()) {
                            total += salary;
                        }

                        double average = total / salaryMap.size();

                        System.out.println("Average Salary: ₹" + average);
                    } else {
                        System.out.println("No employee records found!");
                    }

                    break;

                case 6:

                    System.out.println("\nEmployees earning above ₹50000:");

                    for (Employee6 e : employees) {

                        if (e.getSalary() > 50000) {
                            e.display();
                        }
                    }

                    break;

                case 7:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    if (salaryMap.containsKey(updateId)) {

                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        if (newSalary < 0) {
                            System.out.println("Salary cannot be negative!");
                            break;
                        }

                        boolean updated = dao.updateSalary(updateId, newSalary);

                        if (updated) {

                            salaryMap.put(updateId, newSalary);

                            for (Employee6 e : employees) {

                                if (e.getEmployeeId() == updateId) {
                                    e.setSalary(newSalary);
                                    break;
                                }
                            }

                            System.out.println("Salary updated successfully!");

                        } else {
                            System.out.println("Database update failed!");
                        }

                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;

                case 8:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}