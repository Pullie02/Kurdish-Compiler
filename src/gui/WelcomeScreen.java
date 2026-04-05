package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WelcomeScreen extends JPanel {

    public WelcomeScreen(ActionListener onNext) {
        setLayout(new BorderLayout());

        // Background panel with flag
        FlagBackgroundPanel background = new FlagBackgroundPanel();
        background.setLayout(new GridBagLayout());

        // Glass panel for content
        JPanel glassPanel = new JPanel();
        glassPanel.setLayout(new BoxLayout(glassPanel, BoxLayout.Y_AXIS));
        glassPanel.setBackground(new Color(255, 255, 255, 180));
        glassPanel.setPreferredSize(new Dimension(600, 300));
        glassPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel welcomeLabel = new JLabel("Welcome to the Kurdish Compiler!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.setMaximumSize(new Dimension(120, 40));
        nextButton.addActionListener(onNext);

        glassPanel.add(welcomeLabel);
        glassPanel.add(Box.createVerticalStrut(30));
        glassPanel.add(nextButton);

        background.add(glassPanel);
        add(background, BorderLayout.CENTER);
    }
}
