package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginPage extends JFrame {
    public AdminLoginPage() {
        setTitle("🔐 Admin Login");
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 24);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 20);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 24);

        // Main title
        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        titleLabel.setForeground(new Color(70, 130, 180));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Input fields
        JTextField userField = new JTextField(20);
        JPasswordField passField = new JPasswordField(20);
        userField.setFont(inputFont);
        passField.setFont(inputFont);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setFont(buttonFont);
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setPreferredSize(new Dimension(150, 50));

        // Create form panel with GridLayout (2 rows, 2 columns)
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        formPanel.setOpaque(false);
        formPanel.setMaximumSize(new Dimension(500, 150));

        // Username components
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(labelFont);
        userLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        formPanel.add(userLabel);
        formPanel.add(userField);

        // Password components
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(labelFont);
        passLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        formPanel.add(passLabel);
        formPanel.add(passField);

        // Main wrapper panel
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBorder(BorderFactory.createEmptyBorder(60, 150, 60, 150));
        wrapper.setBackground(Color.WHITE);

        // Add components with proper spacing
        wrapper.add(titleLabel);
        wrapper.add(Box.createVerticalStrut(50)); // Space after title
        wrapper.add(formPanel);
        wrapper.add(Box.createVerticalStrut(30)); // Space before button

        // Center the login button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        wrapper.add(buttonPanel);

        add(wrapper);

        // Login button action
        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "SELECT * FROM admin WHERE username = ? AND password = ?")) {
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "✅ Login successful!");
                    new AdminDashboard();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Invalid credentials.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}