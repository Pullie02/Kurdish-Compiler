// Generated from c:/Users/Derek/eclipse-workspace/CompilerProj/src/minilang/MiniLang.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MiniLangParser}.
 */
public interface MiniLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(MiniLangParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(MiniLangParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#assignStat}.
	 * @param ctx the parse tree
	 */
	void enterAssignStat(MiniLangParser.AssignStatContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#assignStat}.
	 * @param ctx the parse tree
	 */
	void exitAssignStat(MiniLangParser.AssignStatContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#printStat}.
	 * @param ctx the parse tree
	 */
	void enterPrintStat(MiniLangParser.PrintStatContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#printStat}.
	 * @param ctx the parse tree
	 */
	void exitPrintStat(MiniLangParser.PrintStatContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(MiniLangParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(MiniLangParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(MiniLangParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(MiniLangParser.TermContext ctx);
}