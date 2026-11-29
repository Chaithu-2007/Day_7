
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultDAO implements ResultOperations {

    String url = "jdbc:mysql://localhost:3306/exam_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, username, password);
    }

    // INSERT STUDENT RESULT
    @Override
    public void insertResult(StudentResult s) {

        String sql = "INSERT INTO exam_results(studentId, studentName, subject, marks, result) VALUES(?,?,?,?,?)";

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getSubject());
            ps.setInt(4, s.getMarks());
            ps.setString(5, s.getResult());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student result inserted successfully");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // RETRIEVE STUDENT RESULT USING STUDENT ID
    @Override
    public void retrieveResult(int studentId) {

        String sql = "SELECT * FROM exam_results WHERE studentId=?";

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Result ID: " + rs.getInt("resultId"));
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("Result: " + rs.getString("result"));
                System.out.println("---------------------------");
            }

            if (!found) {
                System.out.println("Student result not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE EXAMINATION MARKS
    @Override
    public void updateMarks(int resultId, int marks) {

        String result = marks >= 40 ? "Pass" : "Fail";

        String sql = "UPDATE exam_results SET marks=?, result=? WHERE resultId=?";

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setString(2, result);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Result ID not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY STUDENTS WHO SCORED ABOVE 80
    public void displayAbove80() {

        String sql = "SELECT * FROM exam_results WHERE marks > 80";

        try {
            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("Students Scoring Above 80");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("---------------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // CALCULATE AVERAGE MARKS
    public void averageMarks() {

        String sql = "SELECT AVG(marks) AS average_marks FROM exam_results";

        try {
            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Average Marks: " + rs.getDouble("average_marks"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY HIGHEST MARKS
    public void highestMarks() {

        String sql = "SELECT MAX(marks) AS highest_marks FROM exam_results";

        try {
            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Highest Marks: " + rs.getInt("highest_marks"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE STUDENT RESULT
    public void deleteResult(int resultId) {

        String sql = "DELETE FROM exam_results WHERE resultId=?";

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student result deleted successfully");
            } else {
                System.out.println("Result ID not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}