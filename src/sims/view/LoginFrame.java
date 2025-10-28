/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sims.view;

/**
 *
 * @author liyuteng
 */
import sims.controller.DBHelper;
import sims.controller.UserManager;
import sims.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Login Frame for user authentication
 */
public class LoginFrame extends JFrame {
    
    private UserManager userManager;
    
    // Components
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private JButton btnExit;
    private JLabel lblStatus;
    
    public LoginFrame() {
        // Initialize database and user manager
        DBHelper.getConnection();
        userManager = new UserManager();
        
        initComponents();
        setupFrame();
    }
    
    /**
     * Initialize GUI components
     */
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Title Panel
        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);
        
        // Login Panel
        JPanel loginPanel = createLoginPanel();
        add(loginPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Create title panel
     */
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Student Information Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("SIMS v2.0 - Please Login");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.WHITE);
        
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(subtitleLabel);
        
        return panel;
    }
    
    /**
     * Create login input panel
     */
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblUsername, gbc);
        
        gbc.gridx = 1;
        txtUsername = new JTextField(20);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(txtUsername, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblPassword, gbc);
        
        gbc.gridx = 1;
        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(txtPassword, gbc);
        
        // Status Label
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        lblStatus = new JLabel(" ");
        lblStatus.setFont(new Font("Arial", Font.ITALIC, 12));
        lblStatus.setForeground(Color.RED);
        lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblStatus, gbc);
        
        // Info Label
        gbc.gridy = 3;
        JLabel lblInfo = new JLabel("<html><center>Default accounts:<br>admin/admin123 or user/user123</center></html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 11));
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblInfo, gbc);
        
        // Add Enter key listener
        KeyAdapter enterKeyListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    login();
                }
            }
        };
        txtUsername.addKeyListener(enterKeyListener);
        txtPassword.addKeyListener(enterKeyListener);
        
        return panel;
    }
    
    /**
     * Create button panel
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        
        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setPreferredSize(new Dimension(120, 35));
        btnLogin.setBackground(new Color(46, 204, 113));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(e -> login());
        
        btnRegister = new JButton("Register");
        btnRegister.setFont(new Font("Arial", Font.PLAIN, 14));
        btnRegister.setPreferredSize(new Dimension(120, 35));
        btnRegister.addActionListener(e -> showRegisterDialog());
        
        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("Arial", Font.PLAIN, 14));
        btnExit.setPreferredSize(new Dimension(120, 35));
        btnExit.addActionListener(e -> exitApplication());
        
        panel.add(btnLogin);
        panel.add(btnRegister);
        panel.add(btnExit);
        
        return panel;
    }
    
    /**
     * Setup frame properties
     */
    private void setupFrame() {
        setTitle("SIMS - Login");
        setSize(500, 450);
        setMinimumSize(new Dimension(450, 400));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Set icon (optional)
        // setIconImage(new ImageIcon("path/to/icon.png").getImage());
    }
    
    /**
     * Perform login
     */
    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            lblStatus.setText("Please enter username and password!");
            return;
        }
        
        // Authenticate
        User user = userManager.authenticate(username, password);
        
        if (user != null) {
            lblStatus.setForeground(new Color(46, 204, 113));
            lblStatus.setText("Login successful! Welcome " + user.getFullName());
            
            // Close login window and open main frame
            SwingUtilities.invokeLater(() -> {
                MainFrame mainFrame = new MainFrame(user);
                mainFrame.setVisible(true);
                dispose(); // Close login window
            });
        } else {
            lblStatus.setForeground(Color.RED);
            lblStatus.setText("Invalid username or password!");
            txtPassword.setText("");
        }
    }
    
    /**
     * Show registration dialog
     */
    private void showRegisterDialog() {
        JDialog registerDialog = new JDialog(this, "Register New User", true);
        registerDialog.setLayout(new BorderLayout());
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField txtNewUsername = new JTextField(20);
        JPasswordField txtNewPassword = new JPasswordField(20);
        JPasswordField txtConfirmPassword = new JPasswordField(20);
        JTextField txtFullName = new JTextField(20);
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"user", "admin"});
        
        // Add components
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtNewUsername, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtNewPassword, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtConfirmPassword, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtFullName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbRole, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnRegisterUser = new JButton("Register");
        JButton btnCancel = new JButton("Cancel");
        
        btnRegisterUser.addActionListener(e -> {
            String newUsername = txtNewUsername.getText().trim();
            String newPassword = new String(txtNewPassword.getPassword());
            String confirmPassword = new String(txtConfirmPassword.getPassword());
            String fullName = txtFullName.getText().trim();
            String role = cmbRole.getSelectedItem().toString();
            
            // Validation
            if (newUsername.isEmpty() || newPassword.isEmpty() || fullName.isEmpty()) {
                JOptionPane.showMessageDialog(registerDialog,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(registerDialog,
                    "Passwords do not match!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (newPassword.length() < 6) {
                JOptionPane.showMessageDialog(registerDialog,
                    "Password must be at least 6 characters!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Register user
            User newUser = new User(newUsername, newPassword, role, fullName);
            if (userManager.registerUser(newUser)) {
                JOptionPane.showMessageDialog(registerDialog,
                    "User registered successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                registerDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(registerDialog,
                    "Registration failed! Username may already exist.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnCancel.addActionListener(e -> registerDialog.dispose());
        
        buttonPanel.add(btnRegisterUser);
        buttonPanel.add(btnCancel);
        
        registerDialog.add(formPanel, BorderLayout.CENTER);
        registerDialog.add(buttonPanel, BorderLayout.SOUTH);
        registerDialog.setSize(400, 300);
        registerDialog.setLocationRelativeTo(this);
        registerDialog.setVisible(true);
    }
    
    /**
     * Exit application
     */
    private void exitApplication() {
        DBHelper.closeConnection();
        System.exit(0);
    }
}