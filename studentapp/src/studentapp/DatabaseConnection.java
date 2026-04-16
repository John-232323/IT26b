/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
 
/**
 * DatabaseConnection - Manages MySQL database connection
 * Make sure MySQL is running and the database is created.
 */
public class DatabaseConnection {
 
    // ─── CONFIGURE YOUR DATABASE CREDENTIALS HERE ───────────────────────────
    private static final String HOST     = "localhost";
    private static final String PORT     = "3306";
    private static final String DATABASE = "john";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";          // change if needed
    // ────────────────────────────────────────────────────────────────────────
 
    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
 
    private static Connection connection = null;
 
    /** Returns a live connection, creating one if necessary. */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                "MySQL JDBC Driver not found!\n"
                + "Add mysql-connector-j-x.x.x.jar to your project libraries.",
                "Driver Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Database connection failed!\n"
                + "Error: " + e.getMessage() + "\n\n"
                + "Make sure:\n"
                + "  1. MySQL server is running\n"
                + "  2. Database '" + DATABASE + "' exists\n"
                + "  3. Username/password are correct",
                "Connection Error", JOptionPane.ERROR_MESSAGE);
        }
        return connection;
    }
 
    /** Closes the connection gracefully. */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
 
    /** Quick connectivity test (call from main or init). */
    public static boolean testConnection() {
        Connection conn = getConnection();
        return conn != null;
    }
}
