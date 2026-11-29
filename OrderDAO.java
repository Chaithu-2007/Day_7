import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderDAO {

    String url = "jdbc:mysql://localhost:3306/shopping_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    Connection getConnection() throws Exception {

        return DriverManager.getConnection(url, username, password);
    }

    // INSERT CUSTOMER
    public int insertCustomer(Customer c) {

        String sql = "INSERT INTO customers(customerName, email, phone) VALUES(?,?,?)";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, c.getCustomerName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                int id = rs.getInt(1);
                c.setCustomerId(id);

                con.close();

                System.out.println("Customer inserted successfully");

                return id;
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }

        return 0;
    }

    // INSERT PRODUCT
    public int insertProduct(Product p) {

        String sql = "INSERT INTO products(productName, price) VALUES(?,?)";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, p.getProductName());
            ps.setDouble(2, p.getPrice());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                int id = rs.getInt(1);
                p.setProductId(id);

                con.close();

                System.out.println("Product inserted successfully");

                return id;
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }

        return 0;
    }

    // INSERT ORDER
    public void insertOrder(Order o) {

        String sql = "INSERT INTO orders(customerId, productId, quantity, totalAmount) VALUES(?,?,?,?)";

        try {

            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, o.getCustomer().getCustomerId());
            ps.setInt(2, o.getProduct().getProductId());
            ps.setInt(3, o.getQuantity());
            ps.setDouble(4, o.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Order placed successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // RETRIEVE ORDER DETAILS USING JOIN
    public void displayOrders() {

        String sql = "SELECT c.customerName, p.productName, o.quantity, o.totalAmount "
                   + "FROM orders o "
                   + "JOIN customers c ON o.customerId = c.customerId "
                   + "JOIN products p ON o.productId = p.productId";

        try {

            Connection con = getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n========== ORDER DETAILS ==========");

            while (rs.next()) {

                System.out.println("Customer Name: " +
                    rs.getString("customerName"));

                System.out.println("Product Name: " +
                    rs.getString("productName"));

                System.out.println("Quantity: " +
                    rs.getInt("quantity"));

                System.out.println("Total Amount: " +
                    rs.getDouble("totalAmount"));

                System.out.println("--------------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}