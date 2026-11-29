

import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection1 {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        return DriverManager.getConnection(url, username, password);
    }
}