package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.sql.*;
import java.util.Random;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Panel");
        setSize(1300, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Fonts
        Font titleFont = new Font("Segoe UI", Font.BOLD, 28);
        Font buttonFont = new Font("Segoe UI Emoji", Font.BOLD, 18); // updated for emoji

        // === Logo + Title Panel ===
        JLabel logoLabel = new JLabel();
        ImageIcon logoIcon = new ImageIcon("src/ui/logo.png"); // Adjust path as needed
        Image scaledLogo = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        logoLabel.setIcon(new ImageIcon(scaledLogo));

        JLabel titleLabel = new JLabel("Admin Actions");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(70, 130, 180));
        titleLabel.setBorder(new MatteBorder(0, 0, 2, 0, new Color(70, 130, 180)));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel logoTitlePanel = new JPanel();
        logoTitlePanel.setLayout(new BoxLayout(logoTitlePanel, BoxLayout.Y_AXIS));
        logoTitlePanel.setBackground(Color.WHITE);
        logoTitlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoTitlePanel.add(logoLabel);
        logoTitlePanel.add(Box.createVerticalStrut(10));
        logoTitlePanel.add(titleLabel);

        // Buttons
        JButton addCandidateBtn = new JButton("➕ Add Candidate");
        JButton showCandidatesBtn = new JButton("📋 Show Candidates");
        JButton viewResultBtn = new JButton("📊 View Results");
        JButton backBtn = new JButton("🔙 Back");

        JButton[] buttons = {addCandidateBtn, showCandidatesBtn, viewResultBtn, backBtn};

        for (JButton btn : buttons) {
            btn.setFont(buttonFont); // emoji-supported font
            btn.setMaximumSize(new Dimension(300, 50));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);
            btn.setBackground(new Color(70, 130, 180));
            btn.setForeground(Color.WHITE);
        }

        // === Add Candidate ===
        addCandidateBtn.addActionListener(e -> {
            JFrame addFrame = new JFrame("➕ Add New Candidate");
            addFrame.setSize(800, 500);
            addFrame.setLocationRelativeTo(null);
            addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setBackground(Color.WHITE);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(60, 80, 60, 80));

            JLabel label = new JLabel("Enter Candidate Name:");
            label.setFont(new Font("Segoe UI", Font.BOLD, 28));
            label.setAlignmentX(Component.CENTER_ALIGNMENT);

            JTextField nameField = new JTextField();
            nameField.setFont(new Font("Segoe UI", Font.PLAIN, 24));
            nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

            JButton submitBtn = new JButton("✅ Submit");
            JButton cancelBtn = new JButton("❌ Cancel");

            submitBtn.setBackground(new Color(46, 125, 50));
            submitBtn.setForeground(Color.WHITE);
            cancelBtn.setBackground(new Color(198, 40, 40));
            cancelBtn.setForeground(Color.WHITE);

            submitBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24)); // for emoji
            cancelBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24)); // for emoji
            submitBtn.setFocusPainted(false);
            cancelBtn.setFocusPainted(false);

            submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            cancelBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

            submitBtn.addActionListener(ev -> {
                String name = nameField.getText().trim();
                if (!name.isEmpty()) {
                    try (Connection conn = DBConnection.getConnection();
                         PreparedStatement ps = conn.prepareStatement("INSERT INTO candidates (name, logo) VALUES (?, ?)")) {

                        // Generate random emoji for logo
                        String[] emojis = {"🌹", "🌻", "🌼", "🌷", "🍎", "🍌", "🍇", "🍓", "🍉", "🦜", "🕊️", "🦚", "🦉", "🦢", "🍍", "🥭", "🌺", "💐", "🐦"};
                        Random rand = new Random();
                        String logo = emojis[rand.nextInt(emojis.length)];

                        ps.setString(1, name);
                        ps.setString(2, logo);

                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(addFrame, "✅ Candidate added successfully with logo: " + logo);
                        addFrame.dispose();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(addFrame, "❌ Error: " + ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(addFrame, "⚠️ Name cannot be empty!");
                }
            });

            cancelBtn.addActionListener(ev -> addFrame.dispose());

            panel.add(label);
            panel.add(Box.createVerticalStrut(30));
            panel.add(nameField);
            panel.add(Box.createVerticalStrut(50));
            panel.add(submitBtn);
            panel.add(Box.createVerticalStrut(20));
            panel.add(cancelBtn);

            addFrame.add(panel);
            addFrame.setVisible(true);
        });

        // === Show Candidates ===
        showCandidatesBtn.addActionListener(e -> {
            try (Connection conn = DBConnection.getConnection();
                 Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT name, logo FROM candidates ORDER BY name ASC")) {

                StringBuilder sb = new StringBuilder();
                while (rs.next()) {
                    sb.append(rs.getString("logo")).append(" ")
                            .append(rs.getString("name"))
                            .append("\n\n");
                }

                JFrame listFrame = new JFrame("📋 Candidate List");
                listFrame.setSize(700, 500);
                listFrame.setLocationRelativeTo(null);
                listFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel headingLabel = new JLabel("📋 Candidate List");
                headingLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 28));
                headingLabel.setForeground(new Color(46, 125, 50));
                headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                headingLabel.setHorizontalAlignment(SwingConstants.CENTER);

                JTextArea textArea = new JTextArea(sb.toString());
                textArea.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20)); // emoji support
                textArea.setEditable(false);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setBackground(new Color(240, 255, 240));

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

                JPanel contentPanel = new JPanel(new BorderLayout());
                contentPanel.setBackground(Color.WHITE);
                contentPanel.add(headingLabel, BorderLayout.NORTH);
                contentPanel.add(scrollPane, BorderLayout.CENTER);

                listFrame.add(contentPanel);
                listFrame.setVisible(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage());
            }
        });

        // === View Results ===
        viewResultBtn.addActionListener(e -> {
            try (Connection conn = DBConnection.getConnection();
                 Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT name, logo, vote_count FROM candidates")) {

                StringBuilder sb = new StringBuilder();
                while (rs.next()) {
                    sb.append(rs.getString("logo")).append(" ")
                            .append(rs.getString("name"))
                            .append(" — ")
                            .append(rs.getInt("vote_count"))
                            .append(" votes\n\n");
                }

                JFrame resultFrame = new JFrame("📊 Election Results");
                resultFrame.setSize(700, 500);
                resultFrame.setLocationRelativeTo(null);
                resultFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel headingLabel = new JLabel("📊 Election Results");
                headingLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 28));
                headingLabel.setForeground(new Color(25, 118, 210));
                headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                headingLabel.setHorizontalAlignment(SwingConstants.CENTER);

                JTextArea textArea = new JTextArea(sb.toString());
                textArea.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20)); // emoji support
                textArea.setEditable(false);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setBackground(new Color(245, 245, 245));

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

                JPanel contentPanel = new JPanel(new BorderLayout());
                contentPanel.setBackground(Color.WHITE);
                contentPanel.add(headingLabel, BorderLayout.NORTH);
                contentPanel.add(scrollPane, BorderLayout.CENTER);

                resultFrame.add(contentPanel);
                resultFrame.setVisible(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage());
            }
        });

        // Back Button
        backBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        // Layout main panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 30, 40, 30));

        panel.add(logoTitlePanel);
        panel.add(Box.createVerticalStrut(40));

        for (JButton btn : buttons) {
            panel.add(btn);
            panel.add(Box.createVerticalStrut(20));
        }

        add(panel);
        setVisible(true);
    }
}
