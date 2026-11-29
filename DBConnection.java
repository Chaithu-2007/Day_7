import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/College";
            String username = "root";
            String password = "Chaithu@Mysql2827";

            con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            System.out.println(e);
        }

        return con;
    }
}