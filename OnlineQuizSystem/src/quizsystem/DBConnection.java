package quizsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Handles MySQL database connectivity using JDBC.
 *
 * Update URL, USER, and PASSWORD to match your local MySQL setup.
 *
 * Make sure the MySQL JDBC driver (Connector/J) is on the classpath, e.g.
 *     lib/mysql-connector-j-8.4.0.jar
 */
public class DBConnection {

    // ---- Update these for your environment ----
    private static final String URL =
            "jdbc:mysql://localhost:3306/quiz_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    // -------------------------------------------

    private static Connection connection;

    // Private constructor - this class is just a helper
    private DBConnection() {
    }

    /**
     * Returns a singleton JDBC Connection to the MySQL database.
     * Creates a new connection if one does not already exist.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Load the MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException(
                        "MySQL JDBC Driver not found. "
                                + "Add mysql-connector-j-x.x.x.jar to your classpath.",
                        e);
            }
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    /**
     * Closes the shared connection if it is open.
     * Called once when the program exits.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
