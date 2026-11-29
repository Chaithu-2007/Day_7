
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.LinkedHashMap;

public class OrderDAO8 {

    String url = "jdbc:mysql://localhost:3306/order_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public LinkedHashMap<Integer, Order8> getOrders() {

        LinkedHashMap<Integer, Order8> orders = new LinkedHashMap<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM orders";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Order8 o = new Order8(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(o.getOrderId(), o);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return orders;
    }

    public boolean insertOrder(Order8 o) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, o.getOrderId());
            ps.setString(2, o.getCustomerName());
            ps.setString(3, o.getProductName());
            ps.setDouble(4, o.getTotalAmount());
            ps.setString(5, o.getOrderStatus());

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }

    public boolean updateOrderStatus(int orderId, String status) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "UPDATE orders SET order_status = ? WHERE order_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }

    public boolean deleteOrder(int orderId) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "DELETE FROM orders WHERE order_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, orderId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}