

class Main1 {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(
            201, "Chaithanya", "Software Developer", 35000, "IT"
        );

        Employee e2 = new Employee(
            202, "Bhavana", "HR Manager", 45000, "HR"
        );

        Employee e3 = new Employee(
            203, "Vaishnavi", "Data Analyst", 40000, "Analytics"
        );

        // INSERT EMPLOYEES

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        // SEARCH EMPLOYEE

        System.out.println("\nSearching Employee:");

        Employee result = dao.searchEmployee(201);

        dao.displayEmployee(result);

        // UPDATE SALARY DIRECTLY

        System.out.println("\nUpdating Salary:");

        dao.updateSalary(201, 50000);

        Employee updated1 = dao.searchEmployee(201);

        dao.displayEmployee(updated1);

        // UPDATE SALARY USING PERCENTAGE

        System.out.println("\nIncreasing Salary by Percentage:");

        dao.updateSalary(201, 10, true);

        Employee updated2 = dao.searchEmployee(201);

        dao.displayEmployee(updated2);
    }
}