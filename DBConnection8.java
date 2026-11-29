

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection8 {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_academic_db";

    private static final String USER = "root";

    private static final String PASSWORD = "Chaithu@Mysql2827";

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
