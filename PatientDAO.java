
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void addPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();

            System.out.println("Patient registered successfully!");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void viewPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ALL PATIENT DETAILS =====");

            while (rs.next()) {

                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Patient Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor Name: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));

                System.out.println("--------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void searchPatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nPatient Found!");

                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Patient Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor Name: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));

            } else {

                System.out.println("Patient not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void updateDoctor(int patientId, String doctorName) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, doctorName);
            ps.setInt(2, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Doctor assignment updated successfully!");

            } else {

                System.out.println("Patient not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void deletePatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Patient deleted successfully!");

            } else {

                System.out.println("Patient not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}