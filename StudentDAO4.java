
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.LinkedHashSet;

public class StudentDAO4 {

    String url = "jdbc:mysql://localhost:3306/student_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public LinkedHashSet<String> getStudentNames() {

        LinkedHashSet<String> names = new LinkedHashSet<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT student_name FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                names.add(rs.getString("student_name"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return names;
    }

    public void insertStudent(String name, String department) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO students(student_id, student_name, department) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, (int) (System.currentTimeMillis() % 1000000));
            ps.setString(2, name);
            ps.setString(3, department);

            ps.executeUpdate();

            System.out.println("Student inserted successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}