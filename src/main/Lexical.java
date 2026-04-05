package main;

import java.io.*;
import java.util.*;
import java.util.regex.*;

import kurdlang.Main;

public class Lexical {

    private static final String KEYWORD_PATTERN = "\\b(agar|jga|katek|garanawa|zhmara|nwsin|print)\\b";
    private static final String IDENTIFIER_PATTERN = "\\b[a-zA-Z_][a-zA-Z0-9_]*\\b";
    private static final String STRING_PATTERN = "\"(\\\\.|[^\"\\\\])*\"";
    private static final String NUMBER_PATTERN = "\\b\\d+\\b";
    private static final String OPERATOR_PATTERN = "(==|!=|<=|>=|&&|\\|\\||[+\\-*/=<>!])";
    private static final String SYMBOL_PATTERN = "[(){};,]";
    private static final String WHITESPACE_PATTERN = "\\s+";
    private static final String COMMENT_PATTERN = "//.*|/\\*(.|\\R)*?\\*/";
    private static final String UNKNOWN_PATTERN = ".";

    private static final Pattern TOKEN_PATTERN = Pattern.compile(
        "(?<COMMENT>" + COMMENT_PATTERN + ")|" +
        "(?<KEYWORD>" + KEYWORD_PATTERN + ")|" +
        "(?<IDENTIFIER>" + IDENTIFIER_PATTERN + ")|" +
        "(?<STRING>" + STRING_PATTERN + ")|" +
        "(?<NUMBER>" + NUMBER_PATTERN + ")|" +
        "(?<OPERATOR>" + OPERATOR_PATTERN + ")|" +
        "(?<SYMBOL>" + SYMBOL_PATTERN + ")|" +
        "(?<WHITESPACE>" + WHITESPACE_PATTERN + ")|" +
        "(?<UNKNOWN>" + UNKNOWN_PATTERN + ")"
    );

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String sourceCode = "";

        System.out.println("Choose input method:");
        System.out.println("1. Enter source code via console");
        System.out.println("2. Read source code from a file");
        System.out.print("Enter your choice (1 or 2): ");
        String choiceStr = input.nextLine().trim();
        int choice = Integer.parseInt(choiceStr);

        if (choice == 1) {
            System.out.println("Enter your source code (type 'exit' to finish):");
            StringBuilder builder = new StringBuilder();
            String line;
            while (!(line = input.nextLine()).equals("exit")) {
                builder.append(line).append("\n");
            }
            sourceCode = builder.toString();
        } else if (choice == 2) {
            System.out.print("Enter filename (e.g., src/source_code.txt): ");
            String filename = input.nextLine();
            sourceCode = readSourceCodeFromFile(filename);
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        try (PrintWriter out = new PrintWriter("test.minilang")) {
            out.print(sourceCode);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Lexical analysis output
        StringBuilder lexicalOutput = new StringBuilder();
        for (Token token : scan(sourceCode)) {
            lexicalOutput.append(token).append("\n");
        }

        // Semantic + syntax analysis
        String semanticOutput = Main.runWithInput(sourceCode);

    }

    public static String readSourceCodeFromFile(String filename) {
        StringBuilder sourceCode = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sourceCode.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sourceCode.toString();
    }

    public static List<Token> scan(String sourceCode) {
        List<Token> tokens = new ArrayList<>();
        Matcher matcher = TOKEN_PATTERN.matcher(sourceCode);
        while (matcher.find()) {
            String value = matcher.group();
            if (matcher.group("KEYWORD") != null) {
                tokens.add(new Token("KEYWORD", value));
            } else if (matcher.group("IDENTIFIER") != null) {
                tokens.add(new Token("IDENTIFIER", value));
            } else if (matcher.group("STRING") != null) {
                tokens.add(new Token("STRING", value));
            } else if (matcher.group("NUMBER") != null) {
                tokens.add(new Token("NUMBER", value));
            } else if (matcher.group("OPERATOR") != null) {
                tokens.add(new Token("OPERATOR", value));
            } else if (matcher.group("SYMBOL") != null) {
                tokens.add(new Token("SYMBOL", value));
            } else if (matcher.group("COMMENT") != null) {
                tokens.add(new Token("COMMENT", value));
            } else if (matcher.group("UNKNOWN") != null) {
                tokens.add(new Token("UNKNOWN", value));
            }
        }
        return tokens;
    }

    public static class Token {
        String type, value;
        public Token(String type, String value) {
            this.type = type;
            this.value = value;
        }
        public String toString() {
            return "Token{type='" + type + "', value='" + value + "'}";
        }
    }
}
