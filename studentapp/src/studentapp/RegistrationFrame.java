/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentapp;

/**
 *
 * @author LENOVO
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
 
public class RegistrationFrame extends JFrame {
 
    private static final Color BG       = new Color(15,  23,  42);
    private static final Color PANEL_BG = new Color(30,  41,  59);
    private static final Color ACCENT   = new Color(99, 179, 237);
    private static final Color FG       = new Color(226, 232, 240);
    private static final Color SUBTEXT  = new Color(148, 163, 184);
    private static final Color ERR      = new Color(248, 113, 113);
    private static final Color OK       = new Color(74,  222, 128);
    private static final Color BTN_BG   = new Color(14, 165, 233);
    private static final Color BTN_HV   = new Color(2,  132, 199);
 
    private JTextField     fullNameField;
    private JTextField     emailField;
    private JTextField     usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmField;
    private JLabel         statusLabel;
 
    public RegistrationFrame() {
        initComponents();
    }
 
    private void initComponents() {
        setTitle("Student App – Register");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 660);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG);
 
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(30, 40, 30, 40));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill      = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.weightx   = 1.0;
 
        JLabel icon = new JLabel("📝", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 44));
        gbc.insets = new Insets(0, 0, 4, 0);
        root.add(icon, gbc);
 
        JLabel title = LoginFrame.makeLabel("Create Account", 24, Font.BOLD, ACCENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.insets = new Insets(0, 0, 20, 0);
        root.add(title, gbc);
 
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(PANEL_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(24, 28, 24, 28)
        ));
 
        GridBagConstraints c = new GridBagConstraints();
        c.fill      = GridBagConstraints.HORIZONTAL;
        c.gridwidth = GridBagConstraints.REMAINDER;
        c.weightx   = 1.0;
 
        c.insets = new Insets(4, 0, 4, 0);
        card.add(LoginFrame.makeLabel("Full Name", 12, Font.BOLD, SUBTEXT), c);
        fullNameField = LoginFrame.makeTextField("e.g. Juan Dela Cruz");
        card.add(fullNameField, c);
 
        c.insets = new Insets(10, 0, 4, 0);
        card.add(LoginFrame.makeLabel("Email Address", 12, Font.BOLD, SUBTEXT), c);
        c.insets = new Insets(4, 0, 4, 0);
        emailField = LoginFrame.makeTextField("e.g. juan@email.com");
        card.add(emailField, c);
 
        c.insets = new Insets(10, 0, 4, 0);
        card.add(LoginFrame.makeLabel("Username", 12, Font.BOLD, SUBTEXT), c);
        c.insets = new Insets(4, 0, 4, 0);
        usernameField = LoginFrame.makeTextField("Choose a username");
        card.add(usernameField, c);
 
        c.insets = new Insets(10, 0, 4, 0);
        card.add(LoginFrame.makeLabel("Password", 12, Font.BOLD, SUBTEXT), c);
        c.insets = new Insets(4, 0, 4, 0);
        passwordField = LoginFrame.makePasswordField("At least 6 characters");
        card.add(passwordField, c);
 
        c.insets = new Insets(10, 0, 4, 0);
        card.add(LoginFrame.makeLabel("Confirm Password", 12, Font.BOLD, SUBTEXT), c);
        c.insets = new Insets(4, 0, 4, 0);
        confirmField = LoginFrame.makePasswordField("Re-enter password");
        card.add(confirmField, c);
 
        statusLabel = LoginFrame.makeLabel(" ", 12, Font.PLAIN, ERR);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.insets = new Insets(8, 0, 0, 0);
        card.add(statusLabel, c);
 
        JButton registerBtn = LoginFrame.makeButton("Register", BTN_BG, BTN_HV);
        c.insets = new Insets(14, 0, 8, 0);
        card.add(registerBtn, c);
 
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(71, 85, 105));
        c.insets = new Insets(8, 0, 8, 0);
        card.add(sep, c);
 
        JButton backBtn = LoginFrame.makeButton("Back to Login",
                new Color(51, 65, 85), new Color(71, 85, 105));
        backBtn.setForeground(ACCENT);
        c.insets = new Insets(0, 0, 0, 0);
        card.add(backBtn, c);
 
        gbc.insets = new Insets(0, 0, 0, 0);
        root.add(card, gbc);
        add(root);
 
        registerBtn.addActionListener(e -> doRegister());
        backBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }
 
    private void doRegister() {
        String fullName = fullNameField.getText().trim();
        String email    = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String confirm  = new String(confirmField.getPassword()).trim();
 
        if (fullName.isEmpty() || email.isEmpty() || username.isEmpty()
                || password.isEmpty() || confirm.isEmpty()) {
            setStatus("Please fill in all fields.", true); return;
        }
        if (username.length() < 4) {
            setStatus("Username must be at least 4 characters.", true); return;
        }
        if (password.length() < 6) {
            setStatus("Password must be at least 6 characters.", true); return;
        }
        if (!password.equals(confirm)) {
            setStatus("Passwords do not match.", true); return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            setStatus("Invalid email address.", true); return;
        }
 
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO users (full_name, email, username, password) VALUES (?,?,?,?)"
            );
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, username);
            ps.setString(4, password); 
            ps.executeUpdate();
            ps.close();
 
            setStatus("Account created! Redirecting to login...", false);
            Timer t = new Timer(1200, e -> {
                dispose();
                new LoginFrame().setVisible(true);
            });
            t.setRepeats(false);
            t.start();
 
        } catch (SQLException ex) {
            if (ex.getMessage().contains("Duplicate")) {
                setStatus("Username or email already exists.", true);
            } else {
                setStatus("Error: " + ex.getMessage(), true);
            }
        }
    }
 
    private void setStatus(String msg, boolean error) {
        statusLabel.setText(msg);
        statusLabel.setForeground(error ? ERR : OK);
    }
}
