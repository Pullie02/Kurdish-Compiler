package gui;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.tree.ParseTree;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class ParseTreeFrame extends JFrame {

    public ParseTreeFrame(ParseTree tree, Parser parser, Runnable onNext) {
        super("Parse Tree Viewer");

        TreeViewer viewer = new TreeViewer(Arrays.asList(parser.getRuleNames()), tree);
        viewer.setScale(1.2); // Adjust scale for zoom

        JScrollPane scrollPane = new JScrollPane(viewer);

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> {
            this.dispose();   // close parse tree window
            onNext.run();     // run semantic window
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(nextButton);

        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);

        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}
