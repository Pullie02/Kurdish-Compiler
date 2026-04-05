package kurdlang;

import java.util.ArrayList;
import java.util.List;

public class SemanticAnalyzer extends MiniLangBaseVisitor<Void> {
    private final SymbolTable symbolTable = new SymbolTable();
    private final List<String> errors = new ArrayList<>();

    @Override
    public Void visitVarDecl(MiniLangParser.VarDeclContext ctx) {
        String varName = ctx.ID().getText();
        if (!symbolTable.declare(varName)) {
            errors.add("هەڵە: گۆرە '" + varName + "' پێشتر دیاریکراوە.");
        }
        return null;
    }

    @Override
    public Void visitAssignStat(MiniLangParser.AssignStatContext ctx) {
        String varName = ctx.ID().getText();
        if (!symbolTable.isDeclared(varName)) {
            errors.add("هەڵە: گۆرە '" + varName + "' دیارینەکراوە.");
        }
        visit(ctx.expr());
        return null;
    }

    @Override
    public Void visitPrintStat(MiniLangParser.PrintStatContext ctx) {
        String varName = ctx.ID().getText();
        if (!symbolTable.isDeclared(varName)) {
            errors.add("هەڵە: گۆرە '" + varName + "' دیارینەکراوە.");
        }
        return null;
    }

    @Override
    public Void visitExpr(MiniLangParser.ExprContext ctx) {
        if (ctx.term() != null) {
            visit(ctx.term());
        } else {
            visit(ctx.expr());
            visit(ctx.term());
        }
        return null;
    }

    @Override
    public Void visitTerm(MiniLangParser.TermContext ctx) {
        if (ctx.ID() != null) {
            String varName = ctx.ID().getText();
            if (!symbolTable.isDeclared(varName)) {
                errors.add("هەڵە: گۆرە '" + varName + "' دیارینەکراوە.");
            }
        }
        return null;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public String getErrors() {
        return String.join("\n", errors);
    }
}
