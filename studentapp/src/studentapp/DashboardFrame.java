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
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
 

public class DashboardFrame extends JFrame {
 
   
    private static final Color BG        = new Color(15,  23,  42);
    private static final Color SIDEBAR   = new Color(22,  33,  62);
    private static final Color PANEL_BG  = new Color(30,  41,  59);
    private static final Color ACCENT    = new Color(99, 179, 237);
    private static final Color ACCENT2   = new Color(56, 189, 248);
    private static final Color FG        = new Color(226, 232, 240);
    private static final Color SUBTEXT   = new Color(148, 163, 184);
    private static final Color FIELD_BG  = new Color(51,  65,  85);
    private static final Color BTN_ADD   = new Color(34, 197,  94);   
    private static final Color BTN_UPD   = new Color(234, 179,   8);  
    private static final Color BTN_DEL   = new Color(239,  68,  68);  
    private static final Color BTN_CLR   = new Color(100, 116, 139);  
    private static final Color TBL_HDR   = new Color(14, 165, 233);
    private static final Color TBL_SEL   = new Color(56, 189, 248, 60);
    private static final Color ERR       = new Color(248, 113, 113);
    private static final Color OK        = new Color(74,  222, 128);
 
   
    private final int    userId;
    private final String fullName;
    private final String username;
 
    
    private JTextField studentIdField;
    private JTextField nameField;
    private JTextField courseField;
    private JSpinner   yearSpinner;
    private JTextField emailField;
 
    
    private JTable          table;
    private DefaultTableModel tableModel;
 

    private JButton addBtn;
    private JButton updateBtn;
    private JButton deleteBtn;
    private JButton clearBtn;
 
    private JLabel statusLabel;
    private int    selectedStudentDbId = -1;
 
    
    public DashboardFrame(int userId, String fullName, String username) {
        this.userId   = userId;
        this.fullName = fullName;
        this.username = username;
        initComponents();
        loadStudents();
    }
 
    
    private void initComponents() {
        setTitle("Student App – Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 580));
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());
 
        add(buildSidebar(),  BorderLayout.WEST);
        add(buildMainArea(), BorderLayout.CENTER);
    }
 
    
    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(SIDEBAR);
        side.setPreferredSize(new Dimension(230, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(30, 20, 20, 20));
 
       
        JLabel logo = new JLabel("🎓");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        side.add(logo);
 
        side.add(Box.createVerticalStrut(6));
 
        JLabel appName = new JLabel("Student Portal");
        appName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        appName.setForeground(ACCENT);
        appName.setAlignmentX(Component.CENTER_ALIGNMENT);
        side.add(appName);
 
        side.add(Box.createVerticalStrut(30));
 
        JSeparator sep1 = new JSeparator();
        sep1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep1.setForeground(new Color(71, 85, 105));
        side.add(sep1);
 
        side.add(Box.createVerticalStrut(20));
 
       
        JPanel userCard = new JPanel(new GridLayout(3, 1, 0, 4));
        userCard.setBackground(PANEL_BG);
        userCard.setBorder(new CompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(12, 14, 12, 14)
        ));
        userCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
 
        JLabel avatarLbl = new JLabel("👤  " + fullName);
        avatarLbl.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
        avatarLbl.setForeground(FG);
 
        JLabel unameLbl = new JLabel("@" + username);
        unameLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        unameLbl.setForeground(SUBTEXT);
 
        JLabel roleLbl = new JLabel("● Online");
        roleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        roleLbl.setForeground(OK);
 
        userCard.add(avatarLbl);
        userCard.add(unameLbl);
        userCard.add(roleLbl);
        side.add(userCard);
 
        side.add(Box.createVerticalStrut(20));
 
       
        side.add(sideNavItem("📊  Dashboard", true));
        side.add(Box.createVerticalStrut(6));
        side.add(sideNavItem("👥  Students", false));
 
        side.add(Box.createVerticalGlue());
 
        JSeparator sep2 = new JSeparator();
        sep2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep2.setForeground(new Color(71, 85, 105));
        side.add(sep2);
        side.add(Box.createVerticalStrut(14));
 
        
        JButton logoutBtn = LoginFrame.makeButton("⏻  Logout",
            new Color(127, 29, 29), new Color(153, 27, 27));
        logoutBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.addActionListener(e -> doLogout());
        side.add(logoutBtn);
 
        return side;
    }
 
    private JLabel sideNavItem(String text, boolean active) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        l.setForeground(active ? ACCENT2 : SUBTEXT);
        l.setBorder(new EmptyBorder(8, 10, 8, 10));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (active) l.setBackground(new Color(14, 165, 233, 30));
        return l;
    }
 
    
    private JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout(0, 16));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(24, 24, 24, 24));
 
       
        main.add(buildTopBar(), BorderLayout.NORTH);
 
       
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
            buildFormPanel(), buildTablePanel());
        split.setDividerLocation(310);
        split.setDividerSize(6);
        split.setBackground(BG);
        split.setBorder(null);
        main.add(split, BorderLayout.CENTER);
 
       
        statusLabel = LoginFrame.makeLabel(" ", 12, Font.PLAIN, OK);
        statusLabel.setBorder(new EmptyBorder(4, 0, 0, 0));
        main.add(statusLabel, BorderLayout.SOUTH);
 
        return main;
    }
 
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG);
 
        JLabel heading = LoginFrame.makeLabel("Student Records", 22, Font.BOLD, FG);
        JLabel sub     = LoginFrame.makeLabel("Manage student information – Create, Read, Update, Delete",
                                              13, Font.PLAIN, SUBTEXT);
 
        JPanel left = new JPanel(new GridLayout(2, 1, 0, 2));
        left.setBackground(BG);
        left.add(heading);
        left.add(sub);
        bar.add(left, BorderLayout.WEST);
        return bar;
    }
 
   
    private JPanel buildFormPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(20, 18, 20, 18)
        ));
 
        GridBagConstraints c = new GridBagConstraints();
        c.fill      = GridBagConstraints.HORIZONTAL;
        c.gridwidth = GridBagConstraints.REMAINDER;
        c.weightx   = 1.0;
 
        JLabel formTitle = LoginFrame.makeLabel("Student Form", 15, Font.BOLD, ACCENT);
        c.insets = new Insets(0, 0, 16, 0);
        p.add(formTitle, c);
 
       
        c.insets = new Insets(6, 0, 3, 0);
        p.add(LoginFrame.makeLabel("Student ID *", 11, Font.BOLD, SUBTEXT), c);
        studentIdField = styledField("e.g. 2024-00001");
        c.insets = new Insets(0, 0, 0, 0);
        p.add(studentIdField, c);
 
        c.insets = new Insets(10, 0, 3, 0);
        p.add(LoginFrame.makeLabel("Full Name *", 11, Font.BOLD, SUBTEXT), c);
        nameField = styledField("e.g. Maria Santos");
        c.insets = new Insets(0, 0, 0, 0);
        p.add(nameField, c);
 
        c.insets = new Insets(10, 0, 3, 0);
        p.add(LoginFrame.makeLabel("Course *", 11, Font.BOLD, SUBTEXT), c);
        courseField = styledField("e.g. BS Computer Science");
        c.insets = new Insets(0, 0, 0, 0);
        p.add(courseField, c);
 
        c.insets = new Insets(10, 0, 3, 0);
        p.add(LoginFrame.makeLabel("Year Level *", 11, Font.BOLD, SUBTEXT), c);
        yearSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
        styleSpinner(yearSpinner);
        c.insets = new Insets(0, 0, 0, 0);
        p.add(yearSpinner, c);
 
        c.insets = new Insets(10, 0, 3, 0);
        p.add(LoginFrame.makeLabel("Email", 11, Font.BOLD, SUBTEXT), c);
        emailField = styledField("e.g. maria@email.com");
        c.insets = new Insets(0, 0, 0, 0);
        p.add(emailField, c);
 
        
        c.insets  = new Insets(18, 0, 6, 0);
        c.weighty = 0.0;
        p.add(new JSeparator() {{ setForeground(new Color(71,85,105)); }}, c);
 
        
        JPanel btnGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        btnGrid.setBackground(PANEL_BG);
 
        addBtn    = LoginFrame.makeButton("➕ Add",    BTN_ADD, BTN_ADD.darker());
        updateBtn = LoginFrame.makeButton("✏ Update", BTN_UPD, BTN_UPD.darker());
        deleteBtn = LoginFrame.makeButton("🗑 Delete",  BTN_DEL, BTN_DEL.darker());
        clearBtn  = LoginFrame.makeButton("✖ Clear",   BTN_CLR, BTN_CLR.darker());
 
        btnGrid.add(addBtn);
        btnGrid.add(updateBtn);
        btnGrid.add(deleteBtn);
        btnGrid.add(clearBtn);
 
        c.insets = new Insets(0, 0, 0, 0);
        c.fill   = GridBagConstraints.HORIZONTAL;
        p.add(btnGrid, c);
 
        
        c.weighty = 1.0;
        c.fill    = GridBagConstraints.BOTH;
        p.add(Box.createVerticalGlue(), c);
 
        
        addBtn.addActionListener(e    -> doAdd());
        updateBtn.addActionListener(e -> doUpdate());
        deleteBtn.addActionListener(e -> doDelete());
        clearBtn.addActionListener(e  -> clearForm());
 
        return p;
    }
 
    
    private JPanel buildTablePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(16, 16, 16, 16)
        ));
 
        
        JPanel searchBar = new JPanel(new BorderLayout(8, 0));
        searchBar.setBackground(PANEL_BG);
        searchBar.setBorder(new EmptyBorder(0, 0, 12, 0));
 
        JLabel searchLbl = LoginFrame.makeLabel("Student List", 15, Font.BOLD, ACCENT);
        searchBar.add(searchLbl, BorderLayout.WEST);
 
        JTextField searchField = styledField("Search by name or course…");
        searchField.setPreferredSize(new Dimension(200, 36));
        searchBar.add(searchField, BorderLayout.EAST);
        p.add(searchBar, BorderLayout.NORTH);
 
        
        String[] cols = {"#", "Student ID", "Full Name", "Course", "Year", "Email"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
 
        table = new JTable(tableModel);
        styleTable();
 
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(PANEL_BG);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(22, 33, 62));
        p.add(scroll, BorderLayout.CENTER);
 
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) populateFormFromTable();
        });
 
        
        searchField.addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) {
                filterTable(searchField.getText());
            }
        });
 
        return p;
    }
 
    
    private void doAdd() {
        if (!validateForm()) return;
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO students (student_id, full_name, course, year_level, email) "
                + "VALUES (?,?,?,?,?)"
            );
            ps.setString(1, studentIdField.getText().trim());
            ps.setString(2, nameField.getText().trim());
            ps.setString(3, courseField.getText().trim());
            ps.setInt   (4, (Integer) yearSpinner.getValue());
            ps.setString(5, emailField.getText().trim());
            ps.executeUpdate();
            ps.close();
 
            setStatus("✅ Student added successfully.", false);
            clearForm();
            loadStudents();
        } catch (SQLException ex) {
            if (ex.getMessage().contains("Duplicate"))
                setStatus("❌ Student ID already exists.", true);
            else
                setStatus("❌ Error: " + ex.getMessage(), true);
        }
    }
 
    private void doUpdate() {
        if (selectedStudentDbId == -1) {
            setStatus("⚠ Please select a student from the table first.", true); return;
        }
        if (!validateForm()) return;
 
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE students SET student_id=?, full_name=?, course=?, year_level=?, email=? "
                + "WHERE id=?"
            );
            ps.setString(1, studentIdField.getText().trim());
            ps.setString(2, nameField.getText().trim());
            ps.setString(3, courseField.getText().trim());
            ps.setInt   (4, (Integer) yearSpinner.getValue());
            ps.setString(5, emailField.getText().trim());
            ps.setInt   (6, selectedStudentDbId);
            ps.executeUpdate();
            ps.close();
 
            setStatus("✅ Student updated successfully.", false);
            clearForm();
            loadStudents();
        } catch (SQLException ex) {
            setStatus("❌ Error: " + ex.getMessage(), true);
        }
    }
 
    private void doDelete() {
        if (selectedStudentDbId == -1) {
            setStatus("⚠ Please select a student to delete.", true); return;
        }
 
        int row = table.getSelectedRow();
        String name = (String) tableModel.getValueAt(row, 2);
 
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete student:\n" + name + "?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
 
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM students WHERE id=?"
            );
            ps.setInt(1, selectedStudentDbId);
            ps.executeUpdate();
            ps.close();
 
            setStatus("✅ Student deleted.", false);
            clearForm();
            loadStudents();
        } catch (SQLException ex) {
            setStatus("❌ Error: " + ex.getMessage(), true);
        }
    }
 
    private void loadStudents() {
        tableModel.setRowCount(0);
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT id, student_id, full_name, course, year_level, email "
                + "FROM students ORDER BY id DESC"
            );
            int row = 1;
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    row++,
                    rs.getString("student_id"),
                    rs.getString("full_name"),
                    rs.getString("course"),
                    rs.getInt("year_level"),
                    rs.getString("email")
                });
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            setStatus("❌ Load error: " + ex.getMessage(), true);
        }
    }
 
    
    private void populateFormFromTable() {
        int row = table.getSelectedRow();
        if (row == -1) return;
 
       
        String sid = (String) tableModel.getValueAt(row, 1);
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return;
 
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT id, year_level FROM students WHERE student_id=?"
            );
            ps.setString(1, sid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                selectedStudentDbId = rs.getInt("id");
                yearSpinner.setValue(rs.getInt("year_level"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ignored) {}
 
        studentIdField.setText(sid);
        nameField.setText  ((String)  tableModel.getValueAt(row, 2));
        courseField.setText((String)  tableModel.getValueAt(row, 3));
        emailField.setText ((String)  tableModel.getValueAt(row, 5));
        setStatus("Row selected. Edit fields and click Update.", false);
    }
 
    private void clearForm() {
        studentIdField.setText("");
        nameField.setText("");
        courseField.setText("");
        yearSpinner.setValue(1);
        emailField.setText("");
        selectedStudentDbId = -1;
        table.clearSelection();
    }
 
    private boolean validateForm() {
        if (studentIdField.getText().trim().isEmpty()) {
            setStatus("❌ Student ID is required.", true); return false;
        }
        if (nameField.getText().trim().isEmpty()) {
            setStatus("❌ Full name is required.", true); return false;
        }
        if (courseField.getText().trim().isEmpty()) {
            setStatus("❌ Course is required.", true); return false;
        }
        return true;
    }
 
    private void filterTable(String query) {
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);
        if (query.trim().isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + query, 2, 3));
        }
    }
 
    private void doLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            DatabaseConnection.closeConnection();
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
 
    private void setStatus(String msg, boolean isError) {
        statusLabel.setText(msg);
        statusLabel.setForeground(isError ? ERR : OK);
    }
 
    
    private JTextField styledField(String tip) {
        JTextField f = new JTextField();
        f.setBackground(FIELD_BG);
        f.setForeground(FG);
        f.setCaretColor(ACCENT);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(7, 10, 7, 10)
        ));
        f.setPreferredSize(new Dimension(0, 38));
        f.setToolTipText(tip);
        return f;
    }
 
    private void styleSpinner(JSpinner spinner) {
        spinner.setBackground(FIELD_BG);
        spinner.setForeground(FG);
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spinner.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(71, 85, 105), 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        spinner.setPreferredSize(new Dimension(0, 38));
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor de) {
            de.getTextField().setBackground(FIELD_BG);
            de.getTextField().setForeground(FG);
            de.getTextField().setCaretColor(ACCENT);
        }
    }
 
    private void styleTable() {
        table.setBackground(new Color(22, 33, 62));
        table.setForeground(FG);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(34);
        table.setGridColor(new Color(51, 65, 85));
        table.setSelectionBackground(new Color(14, 165, 233, 70));
        table.setSelectionForeground(Color.WHITE);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFocusable(false);
 
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(0).setMaxWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(110);
        table.getColumnModel().getColumn(2).setPreferredWidth(160);
        table.getColumnModel().getColumn(3).setPreferredWidth(170);
        table.getColumnModel().getColumn(4).setPreferredWidth(50);
        table.getColumnModel().getColumn(5).setPreferredWidth(160);
 
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(14, 165, 233));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 38));
        header.setReorderingAllowed(false);
    }
}
