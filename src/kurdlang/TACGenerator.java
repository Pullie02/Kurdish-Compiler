package kurdlang;

import java.util.ArrayList;
import java.util.List;

public class TACGenerator extends MiniLangBaseVisitor<Void> {
    private final List<String> tacLines = new ArrayList<>();
    private int tempCounter = 1;

    @Override
    public Void visitAssignStat(MiniLangParser.AssignStatContext ctx) {
        String varName = ctx.ID().getText();
        String expr = ctx.expr().getText();

        String tempVar = "t" + tempCounter++;
        tacLines.add(tempVar + " = " + expr);
        tacLines.add(varName + " = " + tempVar);

        return null;
    }

    @Override
    public Void visitPrintStat(MiniLangParser.PrintStatContext ctx) {
        String varName = ctx.ID().getText();
        tacLines.add("print " + varName);
        return null;
    }

    @Override
    public Void visitReturnStatement(MiniLangParser.ReturnStatementContext ctx) {
        if (ctx.expr() != null) {
            tacLines.add("return " + ctx.expr().getText());
        } else {
            tacLines.add("return");
        }
        return null;
    }

    @Override
    public Void visitIfStatement(MiniLangParser.IfStatementContext ctx) {
        String condition = ctx.expr().getText();
        tacLines.add("if " + condition + " goto LABEL_TRUE");
        tacLines.add("goto LABEL_FALSE");
        return null;
    }

    @Override
    public Void visitWhileStatement(MiniLangParser.WhileStatementContext ctx) {
        String condition = ctx.expr().getText();
        tacLines.add("LABEL_LOOP:");
        tacLines.add("if " + condition + " goto LABEL_BODY");
        tacLines.add("goto LABEL_END");
        return null;
    }

    public List<String> getTAC() {
        return tacLines;
    }
}
