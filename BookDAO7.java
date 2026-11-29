
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class BookDAO7 {

    String url = "jdbc:mysql://localhost:3306/library_db";
    String username = "root";
    String password = "Chaithu@Mysql2827";

    public ArrayList<Book7> getBooks() {

        ArrayList<Book7> books = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                Book7 b = new Book7(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("available_copies")
                );

                books.add(b);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return books;
    }

    public boolean insertBook(Book7 b) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setString(4, b.getCategory());
            ps.setInt(5, b.getAvailableCopies());

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }

    public boolean updateCopies(int bookId, int copies) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "UPDATE books SET available_copies = ? WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, copies);
            ps.setInt(2, bookId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }

    public boolean deleteBook(int bookId) {

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "DELETE FROM books WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}