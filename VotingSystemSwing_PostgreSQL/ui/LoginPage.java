package ui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class LoginPage extends JFrame {
    public LoginPage() {
        setTitle("🗳️ Online Voting System");
        setSize(1300, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Use emoji-compatible font
        Font emojiFont = new Font("Segoe UI Emoji", Font.BOLD, 22);

        // Buttons
        JButton adminBtn = new JButton("🛠 Admin Login");
        JButton voterBtn = new JButton("🗳 Voter Login");

        JButton[] buttons = {adminBtn, voterBtn};
        for (JButton btn : buttons) {
            btn.setFont(emojiFont);
            btn.setPreferredSize(new Dimension(250, 60));
            btn.setFocusPainted(false);
            btn.setBackground(new Color(70, 130, 180));
            btn.setForeground(Color.WHITE);
        }

        // Button actions
        adminBtn.addActionListener(e -> {
            dispose();
            new AdminLoginPage();
        });

        voterBtn.addActionListener(e -> {
            dispose();
            new VoterDashboard();
        });

        // Main panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "Welcome to Voting System",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Segoe UI Emoji", Font.BOLD, 26),
                new Color(70, 130, 180)
        ));

        // Spacing
        panel.add(Box.createVerticalStrut(100));

        // Buttons inside panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.add(adminBtn);
        buttonPanel.add(voterBtn);

        // Centering
        JPanel wrapper = new JPanel();
        wrapper.setOpaque(false);
        wrapper.add(buttonPanel);

        panel.add(wrapper);
        add(panel);
        setVisible(true);
    }
}
