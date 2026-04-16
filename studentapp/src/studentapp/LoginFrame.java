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
 
public class LoginFrame extends JFrame {
 
    private static final Color BG        = new Color(15,  23,  42);   // slate-900
    private static final Color PANEL_BG  = new Color(30,  41,  59);   // slate-800
    private static final Color ACCENT    = new Color(99, 179, 237);   // sky-300
    private static final Color ACCENT2   = new Color(56, 189, 248);   // light-blue
    private static final Color FG        = new Color(226, 232, 240);  // slate-200
    private static final Color SUBTEXT   = new Color(148, 163, 184);  // slate-400
    private static final Color FIELD_BG  = new Color(51,  65,  85);   // slate-700
    private static final Color BTN_COLOR = new Color(14, 165, 233);   // sky-500
    private static final Color BTN_HOVER = new Color(2,  132, 199);   // sky-600
    private static final Color ERR_COLOR = new Color(248, 113, 113);  // red-400
 
    private JTextField     usernameField;
    private JPasswordField passwordField;
    private JButton        loginBtn;
    private JButton        registerBtn;
    private JLabel         statusLabel;
 
    public LoginFrame() {
        initComponents();
    }
 
    private void initComponents() {
        setTitle("Student App – Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 580);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG);
 
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(40, 40, 40, 40));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill      = GridBagConstraints.HORIZONTAL;
        gbc.insets    = new Insets(6, 0, 6, 0);
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.weightx   = 1.0;
 
        JLabel icon = new JLabel("🎓", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        gbc.insets = new Insets(0, 0, 4, 0);
        root.add(icon, gbc);
 
        JLabel title = makeLabel("Student Portal", 26, Font.BOLD, ACCENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.insets = new Insets(0, 0, 4, 0);
        root.add(title, gbc);
 
        JLabel subtitle = makeLabel("Sign in to your account", 13, Font.PLAIN, SUBTEXT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.insets = new Insets(0, 0, 28, 0);
        root.add(subtitle, gbc);
 
        JPanel card = new JPanel();
        card.setBackground(PANEL_BG);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(28, 32, 28, 32)
        ));
 
        GridBagConstraints c = new GridBagConstraints();
        c.fill      = GridBagConstraints.HORIZONTAL;
        c.insets    = new Insets(5, 0, 5, 0);
        c.gridwidth = GridBagConstraints.REMAINDER;
        c.weightx   = 1.0;
 
        card.add(makeLabel("Username", 12, Font.BOLD, SUBTEXT), c);
        usernameField = makeTextField("Enter your username");
        card.add(usernameField, c);
 
        c.insets = new Insets(12, 0, 5, 0);
        card.add(makeLabel("Password", 12, Font.BOLD, SUBTEXT), c);
        c.insets = new Insets(5, 0, 5, 0);
        passwordField = makePasswordField("Enter your password");
        card.add(passwordField, c);
 
        statusLabel = makeLabel(" ", 12, Font.PLAIN, ERR_COLOR);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.insets = new Insets(8, 0, 0, 0);
        card.add(statusLabel, c);
 
        loginBtn = makeButton("Sign In", BTN_COLOR, BTN_HOVER);
        c.insets = new Insets(16, 0, 6, 0);
        card.add(loginBtn, c);
 
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(71, 85, 105));
        c.insets = new Insets(10, 0, 10, 0);
        card.add(sep, c);
 
        JLabel noAcc = makeLabel("Don't have an account?", 12, Font.PLAIN, SUBTEXT);
        noAcc.setHorizontalAlignment(SwingConstants.CENTER);
        c.insets = new Insets(0, 0, 6, 0);
        card.add(noAcc, c);
 
        registerBtn = makeButton("Create Account", new Color(51, 65, 85), new Color(71, 85, 105));
        registerBtn.setForeground(ACCENT);
        c.insets = new Insets(0, 0, 0, 0);
        card.add(registerBtn, c);
 
        gbc.insets = new Insets(0, 0, 0, 0);
        root.add(card, gbc);
 
        add(root);
 
        loginBtn.addActionListener(e -> doLogin());
 
        registerBtn.addActionListener(e -> {
            dispose();
            new RegistrationFrame().setVisible(true);
        });
 
        KeyAdapter enterKey = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        };
        usernameField.addKeyListener(enterKey);
        passwordField.addKeyListener(enterKey);
    }
 
    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
 
        if (username.isEmpty() || password.isEmpty()) {
            setStatus("Please fill in all fields.", true);
            return;
        }
 
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, full_name FROM users WHERE username = ? AND password = ?"
            );
            ps.setString(1, username);
            ps.setString(2, password);   
            ResultSet rs = ps.executeQuery();
 
            if (rs.next()) {
                int    userId   = rs.getInt("id");
                String fullName = rs.getString("full_name");
                setStatus("Login successful!", false);
                Timer t = new Timer(600, ev -> {
                    dispose();
                    new DashboardFrame(userId, fullName, username).setVisible(true);
                });
                t.setRepeats(false);
                t.start();
            } else {
                setStatus("Invalid username or password.", true);
                passwordField.setText("");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            setStatus("Database error: " + ex.getMessage(), true);
        }
    }
 
    private void setStatus(String msg, boolean isError) {
        statusLabel.setText(msg);
        statusLabel.setForeground(isError ? ERR_COLOR : new Color(74, 222, 128));
    }
 
    static JLabel makeLabel(String text, int size, int style, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", style, size));
        l.setForeground(color);
        return l;
    }
 
    static JTextField makeTextField(String placeholder) {
        JTextField f = new JTextField(20);
        styleField(f);
        f.setToolTipText(placeholder);
        return f;
    }
 
    static JPasswordField makePasswordField(String placeholder) {
        JPasswordField f = new JPasswordField(20);
        styleField(f);
        f.setToolTipText(placeholder);
        return f;
    }
 
    private static void styleField(JTextField f) {
        f.setBackground(FIELD_BG);
        f.setForeground(FG);
        f.setCaretColor(ACCENT);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        f.setPreferredSize(new Dimension(0, 42));
    }
 
    static JButton makeButton(String text, Color bg, Color hover) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hover : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(0, 44));
        return b;
    }
}
