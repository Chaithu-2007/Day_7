
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashSet;

public class ProductDAO2 {

    String url = "jdbc:mysql://localhost:3306/ecommerce_db";
    String username = "root";
    String password = "YOUR_MYSQL_PASSWORD";

    public HashSet<String> getUniqueCategories() {

        HashSet<String> categories = new HashSet<>();

        String query = "SELECT * FROM products";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                String category = rs.getString("category");
                double price = rs.getDouble("price");

                Product2 p = new Product2(id, name, category, price);

                categories.add(p.getCategory());
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return categories;
    }
}