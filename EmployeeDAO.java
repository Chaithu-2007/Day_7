

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class EmployeeDAO {

    public void insertEmployee(Employee e) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Inserted Successfully");
            }

            ps.close();
            con.close();

        } catch (Exception e1) {

            System.out.println(e1);
        }
    }

    public Employee searchEmployee(int employeeId) {

        Employee e = null;

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                e = new Employee(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("designation"),
                    rs.getDouble("salary"),
                    rs.getString("department")
                );

            } else {

                System.out.println("Employee Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e1) {

            System.out.println(e1);
        }

        return e;
    }

    // Method 1: Update salary directly

    public void updateSalary(int employeeId, double newSalary) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE employees SET salary = ? WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // Method 2: Update salary using percentage increment

    public void updateSalary(int employeeId, double percentage, boolean isPercentage) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Increased by " + percentage + "% Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void displayEmployee(Employee e) {

        if (e != null) {

            System.out.println("\n------ EMPLOYEE DETAILS ------");

            System.out.println("Employee ID: " + e.getEmployeeId());
            System.out.println("Employee Name: " + e.getEmployeeName());
            System.out.println("Designation: " + e.getDesignation());
            System.out.println("Salary: " + e.getSalary());
            System.out.println("Department: " + e.getDepartment());

            System.out.println("------------------------------");
        }
    }
}