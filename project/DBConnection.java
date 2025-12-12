import java.sql.*;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/rentdb";
    private static final String USER = "root";
    private static final String PASS = "pr@24%mah"; // CHANGE THIS

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
