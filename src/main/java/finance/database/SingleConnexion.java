package finance.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingleConnexion {
    String db = "subscriptionmanagerdb";
    String user = "root";
    String pwd = "HelloDaHello";
    String url = "jdbc:mysql://localhost:3306/" + db;
    private static Connection connection = null;

    private SingleConnexion() throws SQLException {
        connection = DriverManager.getConnection(url, user, pwd);
        System.out.println("Connection initialized successfully.");
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            new SingleConnexion();
        }
        return connection;
    }
}
