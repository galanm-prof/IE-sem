// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/GPT-5/Intexp/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link IntExpParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface IntExpParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link IntExpParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(IntExpParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link IntExpParser#variable_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable_declaration(IntExpParser.Variable_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link IntExpParser#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(IntExpParser.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link IntExpParser#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(IntExpParser.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link IntExpParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(IntExpParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link IntExpParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(IntExpParser.ExpressionContext ctx);
}