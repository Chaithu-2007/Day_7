
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class VehicleDAO {

    String url = "jdbc:mysql://localhost:3306/vehicle_db";
    String username = "root";
    String password = "your_password";

    Connection getConnection() throws Exception {

        return DriverManager.getConnection(url, username, password);
    }

    // INSERT VEHICLE
    public void insertVehicle(Vehicle v) {

        String sql = "INSERT INTO vehicles(vehicleName, vehicleType, rentPerDay, availability) VALUES(?,?,?,?)";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, v.getVehicleName());
            ps.setString(2, v.getVehicleType());
            ps.setDouble(3, v.getRentPerDay());
            ps.setString(4, v.getAvailability());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle inserted successfully");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // DISPLAY AVAILABLE VEHICLES
    public void displayAvailableVehicles() {

        String sql = "SELECT * FROM vehicles WHERE availability='Available'";

        try {

            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== AVAILABLE VEHICLES =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                System.out.println("Availability: " + rs.getString("availability"));

                System.out.println("---------------------------");
            }

            if (!found) {
                System.out.println("No available vehicles");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // SEARCH VEHICLE BY ID
    public void searchVehicle(int vehicleId) {

        String sql = "SELECT * FROM vehicles WHERE vehicleId=?";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, vehicleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== VEHICLE DETAILS =====");

                System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                System.out.println("Availability: " + rs.getString("availability"));

            } else {

                System.out.println("Vehicle not found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // UPDATE VEHICLE AVAILABILITY
    public void updateAvailability(int vehicleId, String availability) {

        String sql = "UPDATE vehicles SET availability=? WHERE vehicleId=?";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, availability);
            ps.setInt(2, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Vehicle availability updated successfully");

            } else {

                System.out.println("Vehicle ID not found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // DISPLAY ALL VEHICLES
    public void displayAllVehicles() {

        String sql = "SELECT * FROM vehicles";

        try {

            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== ALL VEHICLES =====");

            while (rs.next()) {

                System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                System.out.println("Availability: " + rs.getString("availability"));

                System.out.println("---------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}