
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class ProductDAO5 {

    String url = "jdbc:mysql://localhost:3306/product_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public ArrayList<Product5> getProducts() {

        ArrayList<Product5> products = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Product5 p = new Product5(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity")
                );

                products.add(p);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return products;
    }

    public boolean updatePrice(int productId, double newPrice) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "UPDATE products SET price = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, newPrice);
            ps.setInt(2, productId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}