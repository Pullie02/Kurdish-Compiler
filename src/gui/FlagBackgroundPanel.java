package gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class FlagBackgroundPanel extends JPanel {
    private Image background;

    public FlagBackgroundPanel() {
        try {
            background = ImageIO.read(getClass().getResource("/resources/flag.jpg"));
        } catch (IOException e) {
            System.err.println("Failed to load flag.jpg from /resources folder.");
        }
        setLayout(null); // Allows precise placement of panels
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null) {
            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
