package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TACResultScreen extends JPanel {

    public TACResultScreen(List<String> tacLines) {
        setLayout(new BorderLayout());

        JTextArea tacArea = new JTextArea();
        tacArea.setEditable(false);
        tacArea.setFont(new Font("Courier New", Font.PLAIN, 14));

        StringBuilder builder = new StringBuilder();
        for (String line : tacLines) {
            builder.append(line).append("\n");
        }

        tacArea.setText(builder.toString());
        JScrollPane scrollPane = new JScrollPane(tacArea);
        add(scrollPane, BorderLayout.CENTER);
    }
}
