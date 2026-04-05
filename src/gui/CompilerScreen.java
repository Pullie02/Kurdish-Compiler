package gui;

import main.Lexical;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import kurdlang.MiniLangLexer;
import kurdlang.MiniLangParser;
import kurdlang.TACGenerator;

import javax.swing.*;
import java.awt.*;
import java.io.PrintWriter;
import java.util.List;

public class CompilerScreen extends JPanel {

    private final JTextArea inputArea = new JTextArea();

    public CompilerScreen() {
        setLayout(new BorderLayout());

        // Background with flag
        FlagBackgroundPanel background = new FlagBackgroundPanel();
        background.setLayout(new GridBagLayout()); // centers the glass panel
        add(background, BorderLayout.CENTER);

        // Glass-style container
        JPanel glassPanel = new JPanel();
        glassPanel.setLayout(new BoxLayout(glassPanel, BoxLayout.Y_AXIS));
        glassPanel.setBackground(new Color(255, 255, 255, 180));
        glassPanel.setPreferredSize(new Dimension(800, 500));
        glassPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Example label
        JLabel exampleLabel = new JLabel("Example");
        exampleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        exampleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Example text
        JTextArea exampleArea = new JTextArea("""
                zhmara x,
                nwsin name,
                x = 5,
                name = "kurdish",
                chapkrdn(x),
                """);
        exampleArea.setEditable(false);
        exampleArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        JScrollPane exampleScroll = new JScrollPane(exampleArea);
        exampleScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        exampleScroll.setPreferredSize(new Dimension(750, 100));

        // Input label
        JLabel inputLabel = new JLabel("Write Your Code Below");
        inputLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        inputLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Input area
        inputArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setPreferredSize(new Dimension(750, 150));
        inputScroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Analyze button
        JButton analyzeButton = new JButton("Analyze");
        analyzeButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        analyzeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        analyzeButton.setMaximumSize(new Dimension(150, 40));
        analyzeButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        analyzeButton.addActionListener(e -> runAnalysis());

        // Add to glass panel
        glassPanel.add(exampleLabel);
        glassPanel.add(exampleScroll);
        glassPanel.add(inputLabel);
        glassPanel.add(inputScroll);
        glassPanel.add(analyzeButton);

        // Center the glass panel on background
        background.add(glassPanel);
    }

    private void runAnalysis() {
        String code = inputArea.getText().trim();
        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter some code first.");
            return;
        }

        try (PrintWriter out = new PrintWriter("test.minilang")) {
            out.print(code);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to write to file.");
            return;
        }

        showLexerWindow(code);
    }

    private void showLexerWindow(String code) {
        JFrame lexFrame = new JFrame("Lexical Analysis");
        lexFrame.setSize(600, 400);
        lexFrame.setLocationRelativeTo(null);
        lexFrame.setLayout(new BorderLayout());

        JTextArea lexText = new JTextArea();
        lexText.setFont(new Font("Courier New", Font.PLAIN, 13));
        lexText.setEditable(false);
        JScrollPane scroll = new JScrollPane(lexText);

        StringBuilder lexOutput = new StringBuilder();
        for (Lexical.Token t : Lexical.scan(code)) {
            lexOutput.append(t).append("\n");
        }
        lexText.setText(lexOutput.toString());

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> {
            lexFrame.dispose();
            showParseTree(code);
        });

        lexFrame.add(scroll, BorderLayout.CENTER);
        lexFrame.add(nextButton, BorderLayout.SOUTH);
        lexFrame.setVisible(true);
    }

    private void showParseTree(String code) {
        try {
            CharStream input = CharStreams.fromString(code);
            MiniLangLexer lexer = new MiniLangLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            MiniLangParser parser = new MiniLangParser(tokens);
            ParseTree tree = parser.program();

            ParseTreeFrame treeFrame = new ParseTreeFrame(tree, parser, () -> {
                String result = kurdlang.Main.runWithInput(code);
                JFrame semFrame = new JFrame("Semantic Analysis");
                semFrame.setSize(600, 400);
                semFrame.setLocationRelativeTo(null);
                semFrame.add(new SemanticResultScreen(result));

                JButton nextToTAC = new JButton("Next to TAC");
                nextToTAC.addActionListener(e2 -> {
                    semFrame.dispose();
                    showTACWindow(tree);
                });

                semFrame.add(nextToTAC, BorderLayout.SOUTH);
                semFrame.setVisible(true);
            });

            treeFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error showing parse tree: " + ex.getMessage());
        }
    }

    private void showTACWindow(ParseTree tree) {
        try {
            TACGenerator tacGen = new TACGenerator();
            tacGen.visit(tree);
            java.util.List<String> tacLines = tacGen.getTAC();

            JFrame tacFrame = new JFrame("Three Address Code (TAC)");
            tacFrame.setSize(600, 400);
            tacFrame.setLocationRelativeTo(null);

            JTextArea tacArea = new JTextArea();
            tacArea.setFont(new Font("Courier New", Font.PLAIN, 14));
            tacArea.setEditable(false);

            StringBuilder builder = new StringBuilder();
            for (String line : tacLines) {
                builder.append(line).append("\n");
            }
            tacArea.setText(builder.toString());

            tacFrame.add(new JScrollPane(tacArea), BorderLayout.CENTER);
            tacFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating TAC: " + ex.getMessage());
        }
    }
}
