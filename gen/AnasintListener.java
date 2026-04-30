// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/GPT-5/Intexp/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variable_declaration}.
	 * @param ctx the parse tree
	 */
	void enterVariable_declaration(Anasint.Variable_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variable_declaration}.
	 * @param ctx the parse tree
	 */
	void exitVariable_declaration(Anasint.Variable_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Anasint.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Anasint.ExpressionContext ctx);
}