package gui;

import javax.swing.*;
import java.awt.*;

public class SemanticResultScreen extends JPanel {

    public SemanticResultScreen(String result) {
        setLayout(new BorderLayout());

        JTextArea resultArea = new JTextArea(result);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        resultArea.setBorder(BorderFactory.createTitledBorder("Semantic Analysis Result"));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane, BorderLayout.CENTER);
    }
}
