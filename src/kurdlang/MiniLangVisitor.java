// Generated from MiniLang.g4 by ANTLR 4.13.1
package kurdlang;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MiniLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MiniLangVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(MiniLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(MiniLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(MiniLangParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#assignStat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStat(MiniLangParser.AssignStatContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#printStat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStat(MiniLangParser.PrintStatContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(MiniLangParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(MiniLangParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(MiniLangParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(MiniLangParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MiniLangParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(MiniLangParser.TermContext ctx);
}