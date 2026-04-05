package gui;

import javax.swing.*;

import kurdlang.Main;

import java.awt.*;

public class ParseTreeScreen extends JPanel {

    public ParseTreeScreen(String code) {
        setLayout(new BorderLayout());

        JTextArea treeArea = new JTextArea();
        treeArea.setEditable(false);
        treeArea.setFont(new Font("Courier New", Font.PLAIN, 13));
        treeArea.setBorder(BorderFactory.createTitledBorder("Parse Tree"));

        JScrollPane scrollPane = new JScrollPane(treeArea);
        add(scrollPane, BorderLayout.CENTER);
    }
}
