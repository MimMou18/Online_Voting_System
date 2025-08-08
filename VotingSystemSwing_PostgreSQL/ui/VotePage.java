package ui;

import db.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class VotePage extends JFrame {
    public VotePage(int voterId) {
        setTitle("🗳️ Cast Your Vote");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(" Select Your Candidate");
        titleLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 26));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(30));

        ArrayList<Integer> candidateIds = new ArrayList<>();
        ButtonGroup group = new ButtonGroup();

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name, logo FROM candidates")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String logo = rs.getString("logo");

                // Use emoji-compatible font
                JRadioButton radio = new JRadioButton(logo + " " + name);
                radio.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
                radio.setAlignmentX(Component.CENTER_ALIGNMENT);
                panel.add(radio);
                panel.add(Box.createVerticalStrut(15));

                group.add(radio);
                candidateIds.add(id);

                // Attach ID to button
                radio.setActionCommand(String.valueOf(id));
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error loading candidates: " + e.getMessage());
        }

        panel.add(Box.createVerticalStrut(40));

        JButton voteBtn = new JButton("✅ Submit Vote");
        voteBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24));
        voteBtn.setBackground(new Color(46, 125, 50));
        voteBtn.setForeground(Color.WHITE);
        voteBtn.setFocusPainted(false);
        voteBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        voteBtn.addActionListener(ev -> {
            ButtonModel selected = group.getSelection();
            if (selected != null) {
                int selectedId = Integer.parseInt(selected.getActionCommand());
                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement ps = conn.prepareStatement("UPDATE candidates SET vote_count = vote_count + 1 WHERE id = ?")) {
                    ps.setInt(1, selectedId);
                    ps.executeUpdate();

                    // Mark voter as voted
                    try (PreparedStatement markVoted = conn.prepareStatement("UPDATE voters SET has_voted = true WHERE id = ?")) {
                        markVoted.setInt(1, voterId);
                        markVoted.executeUpdate();
                    }

                    JOptionPane.showMessageDialog(this, "🎉 Vote cast successfully!");
                    dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Please select a candidate!");
            }
        });

        panel.add(voteBtn);
        add(panel);
        setVisible(true);
    }
}
