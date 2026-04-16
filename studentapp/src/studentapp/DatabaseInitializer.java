/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentapp;

/**
 *
 * @author LENOVO
 */
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
 
public class DatabaseInitializer {
 
    public static void initialize() {
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try (Statement stmt = conn.createStatement()) {
 
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS users ("
                + "  id         INT AUTO_INCREMENT PRIMARY KEY,"
                + "  username   VARCHAR(50)  NOT NULL UNIQUE,"
                + "  password   VARCHAR(255) NOT NULL,"
                + "  email      VARCHAR(100) NOT NULL UNIQUE,"
                + "  full_name  VARCHAR(100) NOT NULL,"
                + "  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")"
            );
 
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS students ("
                + "  id         INT AUTO_INCREMENT PRIMARY KEY,"
                + "  student_id VARCHAR(20)  NOT NULL UNIQUE,"
                + "  full_name  VARCHAR(100) NOT NULL,"
                + "  course     VARCHAR(100) NOT NULL,"
                + "  year_level INT          NOT NULL,"
                + "  email      VARCHAR(100),"
                + "  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")"
            );
 
            System.out.println("[DB] Tables initialized successfully.");
 
        } catch (SQLException e) {
            System.err.println("[DB] Initialization error: " + e.getMessage());
        }
    }
}
