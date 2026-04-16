/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentapp;

/**
 *
 * @author LENOVO
 */
import javax.swing.*;
 
/**
 * StudentApp – Main entry point.
 *
 * Run this class to launch the application.
 *
 * Prerequisites:
 *   1. MySQL server running
 *   2. Database "student_app_db" created  (or let the app create it)
 *   3. mysql-connector-j-x.x.x.jar in the project's Libraries node
 *   4. Adjust credentials in DatabaseConnection.java if needed
 */
public class Studentapp {
 
    public static void main(String[] args) {
        // Use system look-and-feel or Nimbus as fallback
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}
 
        SwingUtilities.invokeLater(() -> {
            // 1. Verify DB connection
            if (!DatabaseConnection.testConnection()) return; // message shown inside
 
            // 2. Create tables (idempotent)
            DatabaseInitializer.initialize();
 
            // 3. Show login
            new LoginFrame().setVisible(true);
        });
    }
}
