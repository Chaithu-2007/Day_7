
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryDAO {

    public void addBook(Book b) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, b.getBookId());
            ps.setString(2, b.getBookName());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getAvailableCopies());

            ps.executeUpdate();

            System.out.println("Book added successfully!");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void viewBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ALL BOOKS =====");

            while (rs.next()) {

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

                System.out.println("-----------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void searchBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nBook Found!");

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

            } else {

                System.out.println("Book not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void registerMember(LibraryMember member, String memberType) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO members VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, memberType);

            ps.executeUpdate();

            System.out.println("Member registered successfully!");

            member.displayMember();

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void viewMembers() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM members";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== LIBRARY MEMBERS =====");

            while (rs.next()) {

                System.out.println("Member ID: " + rs.getInt("memberId"));
                System.out.println("Member Name: " + rs.getString("memberName"));
                System.out.println("Member Type: " + rs.getString("memberType"));

                System.out.println("-----------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void issueBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Book issued successfully!");

            } else {

                System.out.println("Book not found or no copies available!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void returnBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Book returned successfully!");

            } else {

                System.out.println("Book not found!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void viewAvailableBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== AVAILABLE BOOKS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

                System.out.println("-----------------------");
            }

            if (!found) {

                System.out.println("No books available!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}