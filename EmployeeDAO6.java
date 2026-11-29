
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class EmployeeDAO6 {

    String url = "jdbc:mysql://localhost:3306/employee_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public ArrayList<Employee6> getEmployees() {

        ArrayList<Employee6> employees = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Employee6 e = new Employee6(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employees.add(e);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return employees;
    }

    public boolean updateSalary(int employeeId, double newSalary) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}