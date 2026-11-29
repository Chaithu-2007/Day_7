

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeeDAO1 {

    String url = "jdbc:mysql://localhost:3306/employee_db";
    String username = "root";
    String password = "your_password";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public void retrieveEmployees(HashMap<Integer, Employee1> employees) {

        String sql = "SELECT * FROM employees";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            employees.clear();

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                Employee1 e = new Employee1(id, name, department, salary);

                employees.put(id, e);
            }

            System.out.println("Employees retrieved successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertEmployee(Employee1 e, HashMap<Integer, Employee1> employees) {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                employees.put(e.getEmployeeId(), e);
                System.out.println("Employee inserted successfully!");
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void displayEmployees(HashMap<Integer, Employee1> employees) {

        if (employees.isEmpty()) {
            System.out.println("No employees found");
            return;
        }

        for (Map.Entry<Integer, Employee1> entry : employees.entrySet()) {

            System.out.println("Key: " + entry.getKey());

            Employee1 e = entry.getValue();

            e.display();
        }
    }

    public void searchEmployee(int id, HashMap<Integer, Employee1> employees) {

        Employee1 e = employees.get(id);

        if (e != null) {
            System.out.println("Employee found!");
            e.display();
        } else {
            System.out.println("Employee not found");
        }
    }

    public void checkEmployee(int id, HashMap<Integer, Employee1> employees) {

        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists");
        } else {
            System.out.println("Employee ID does not exist");
        }
    }

    public void updateSalary(int id, double salary, HashMap<Integer, Employee1> employees) {

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Employee1 e = employees.get(id);

                if (e != null) {
                    e.setSalary(salary);
                }

                System.out.println("Salary updated successfully!");

            } else {
                System.out.println("Employee not found in database");
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void removeEmployee(int id, HashMap<Integer, Employee1> employees) {

        Employee1 removed = employees.remove(id);

        if (removed != null) {
            System.out.println("Employee removed from HashMap successfully!");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void displayByDepartment(String department, HashMap<Integer, Employee1> employees) {

        boolean found = false;

        for (Map.Entry<Integer, Employee1> entry : employees.entrySet()) {

            Employee1 e = entry.getValue();

            if (e.getDepartment().equalsIgnoreCase(department)) {

                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department");
        }
    }
}
