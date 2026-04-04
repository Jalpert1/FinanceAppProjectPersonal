package teamproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Points to the remote IP provided, port 3306, and database 'group_1'
    private static final String URL = "jdbc:mysql://149.255.39.15:3306/group_1?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "group_1";
    private static final String PASSWORD = "1_617WoDSkdaHCW2D3uLkv";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}