package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TutorialScreen extends JPanel {

    public TutorialScreen(ActionListener onNext) {
        setLayout(new BorderLayout());

        // Background panel with flag
        FlagBackgroundPanel background = new FlagBackgroundPanel();
        background.setLayout(new GridBagLayout());

        // Glass panel for content
        JPanel glassPanel = new JPanel(new BorderLayout());
        glassPanel.setBackground(new Color(255, 255, 255, 180));
        glassPanel.setPreferredSize(new Dimension(800, 500));
        glassPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextArea tutorialText = new JTextArea("""
                 Mini Tutorial 

                - Declare variables:
                  zhmara x,
                  nwsin text,

                - Assign values:
                  x = 5,
                  text = "hello",

                - Print values:
                  chapkrdn(x),

                - Use agar (if), jga (else), katek (while) and garanawa (return)

                - Statements must end with a comma ,
                """);
        tutorialText.setEditable(false);
        tutorialText.setFont(new Font("Monospaced", Font.PLAIN, 16));
        tutorialText.setMargin(new Insets(10, 10, 10, 10));
        tutorialText.setLineWrap(true);
        tutorialText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(tutorialText);
        scrollPane.setPreferredSize(new Dimension(750, 400));

        JButton nextButton = new JButton("Next");
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        nextButton.setPreferredSize(new Dimension(100, 40));
        nextButton.addActionListener(onNext);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(nextButton);

        glassPanel.add(scrollPane, BorderLayout.CENTER);
        glassPanel.add(buttonPanel, BorderLayout.SOUTH);

        background.add(glassPanel);
        add(background, BorderLayout.CENTER);
    }
}
