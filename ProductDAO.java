
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO implements ProductOperations {

    @Override
    public void addProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            ps.executeUpdate();

            System.out.println("Product added successfully!");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    @Override
    public void viewProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== PRODUCT DETAILS =====");

            while (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    @Override
    public void searchProduct(int productId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nProduct Found!");

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));

            } else {

                System.out.println("Product not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    @Override
    public void updateProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE products SET productName = ?, category = ?, price = ?, stockQuantity = ? WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Product updated successfully!");

            } else {

                System.out.println("Product not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    @Override
    public void deleteProduct(int productId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM products WHERE productId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Product deleted successfully!");

            } else {

                System.out.println("Product not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    @Override
    public void viewLowStockProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products WHERE stockQuantity < 10";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== LOW STOCK PRODUCTS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Stock Quantity: " + rs.getInt("stockQuantity"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No low-stock products found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}