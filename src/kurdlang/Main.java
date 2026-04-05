package kurdlang;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
    public static String runWithInput(String code) {
        try {
            CharStream input = CharStreams.fromString(code);
            MiniLangLexer lexer = new MiniLangLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            MiniLangParser parser = new MiniLangParser(tokens);

            // Capture syntax errors
            SyntaxErrorListener errorListener = new SyntaxErrorListener();
            parser.removeErrorListeners();
            parser.addErrorListener(errorListener);

            ParseTree tree = parser.program();

            if (errorListener.hasErrors()) {
                return "Syntax Error:\n" + errorListener.getErrors();
            }

            if (tree == null) {
                return "Error: Could not generate parse tree.";
            }

            SemanticAnalyzer analyzer = new SemanticAnalyzer();
            analyzer.visit(tree);

            if (analyzer.hasErrors()) {
                return "Semantic Errors:\n" + analyzer.getErrors();
            } else {
                return "Success: No semantic errors found.";
            }

        } catch (Exception e) {
            return "General Error: " + e.getMessage();
        }
    }

    // Custom SyntaxErrorListener class
    public static class SyntaxErrorListener extends BaseErrorListener {
        private final StringBuilder errors = new StringBuilder();

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                int line, int charPositionInLine,
                                String msg, RecognitionException e) {
            errors.append("Line ")
                  .append(line)
                  .append(", Position ")
                  .append(charPositionInLine)
                  .append(": ")
                  .append(msg)
                  .append("\n");
        }

        public boolean hasErrors() {
            return errors.length() > 0;
        }

        public String getErrors() {
            return errors.toString();
        }
    }
}
