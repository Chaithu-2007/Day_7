

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection2 {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/bank_db";
            String username = "root";
            String password = "Chaithu@Mysql2827";

            con = DriverManager.getConnection(url, username, password);

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}