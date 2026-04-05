package gui;

import javax.swing.*;

public class GUIController {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kurdish Compiler");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 800);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            WelcomeScreen welcome = new WelcomeScreen(e1 -> {
                frame.setContentPane(new TutorialScreen(e2 -> {
                    frame.setContentPane(new CompilerScreen());
                    frame.revalidate();
                }));
                frame.revalidate();
            });

            frame.setContentPane(welcome);
            frame.setVisible(true);
        });
    }
}
