import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

class StudentDAO {

    public void insertStudent(Studentt s) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Inserted Successfully");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void displayStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n------ STUDENT DETAILS ------");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("studentId"));

                System.out.println("Student Name: " + rs.getString("studentName"));

                System.out.println("Age: " + rs.getInt("age"));

                System.out.println("Department: " + rs.getString("department"));

                System.out.println("Email: " + rs.getString("email"));

                System.out.println("-----------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}