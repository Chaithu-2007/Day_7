
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.TreeMap;

public class CustomerDAO2 {

    String url = "jdbc:mysql://localhost:3306/customer_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public TreeMap<Integer, Customer2> getAllCustomers() {

        TreeMap<Integer, Customer2> customers = new TreeMap<>();

        String query = "SELECT * FROM customers";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("customer_id");
                String name = rs.getString("customer_name");
                String phone = rs.getString("phone_number");
                String city = rs.getString("city");

                Customer2 c = new Customer2(id, name, phone, city);

                customers.put(id, c);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return customers;
    }

    public boolean updatePhoneNumber(int id, String phone) {

        String query = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, phone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}