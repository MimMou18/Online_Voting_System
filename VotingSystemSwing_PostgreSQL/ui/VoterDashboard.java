package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VoterDashboard extends JFrame {
    public VoterDashboard() {
        setTitle("Voter Login");
        setSize(1300, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Fonts
        Font labelFont = new Font("Segoe UI", Font.BOLD, 24);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 20);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 24);

        // Title label
        JLabel titleLabel = new JLabel("Voter Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        titleLabel.setForeground(new Color(70, 130, 180));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Input fields
        JTextField emailField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        emailField.setFont(inputFont);
        passwordField.setFont(inputFont);

        emailField.setPreferredSize(new Dimension(300, 35));
        passwordField.setPreferredSize(new Dimension(300, 35));

        // Labels
        JLabel emailLabel = new JLabel("Email:");
        JLabel passLabel = new JLabel("Password:");
        emailLabel.setFont(labelFont);
        passLabel.setFont(labelFont);
        emailLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        passLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        // Form panel using GridBagLayout for better alignment
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setMaximumSize(new Dimension(650, 200));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        // Email Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(emailLabel, gbc);

        // Email Field
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(emailField, gbc);

        // Password Label
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(passLabel, gbc);

        // Password Field
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(passwordField, gbc);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setFont(buttonFont);
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setPreferredSize(new Dimension(150, 50));

        // Wrapper panel
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBorder(BorderFactory.createEmptyBorder(60, 150, 60, 150));
        wrapper.setBackground(Color.WHITE);

        wrapper.add(titleLabel);
        wrapper.add(Box.createVerticalStrut(50));
        wrapper.add(formPanel);
        wrapper.add(Box.createVerticalStrut(30));

        // Button panel to center the login button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        wrapper.add(buttonPanel);

        add(wrapper);

        // Login button action
        loginButton.addActionListener(e -> {
            String email = emailField.getText();
            String pass = new String(passwordField.getPassword());

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "SELECT * FROM voters WHERE email=? AND password=?")) {

                ps.setString(1, email);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    boolean hasVoted = rs.getBoolean("has_voted");
                    if (hasVoted) {
                        JOptionPane.showMessageDialog(this, "You have already voted.");
                    } else {
                        int voterId = rs.getInt("id");
                        new VotePage(voterId);
                        dispose();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setVisible(true);
    }
}
