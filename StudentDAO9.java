

import java.sql.*;
import java.util.*;



public class StudentDAO9 {

    public ArrayList<Student9> getAllStudents() {

        ArrayList<Student9> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student9 s = new Student9(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age")
                );

                students.add(s);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return students;
    }

    public ArrayList<StudentMarks> getAllMarks() {

        ArrayList<StudentMarks> marksList = new ArrayList<>();

        String sql = "SELECT * FROM marks";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                StudentMarks sm = new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                );

                marksList.add(sm);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return marksList;
    }

    public boolean insertStudent(Student9 s) {

        String sql =
            "INSERT INTO students VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean insertMarks(StudentMarks sm) {

        String sql =
            "INSERT INTO marks VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sm.getMarkId());
            ps.setInt(2, sm.getStudentId());
            ps.setString(3, sm.getSubject());
            ps.setInt(4, sm.getMarks());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean updateMarks(int markId, int newMarks) {

        String sql =
            "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public boolean deleteStudent(int studentId) {

        String sql =
            "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection8.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
}
