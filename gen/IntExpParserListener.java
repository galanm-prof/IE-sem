// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/GPT-5/Intexp/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link IntExpParser}.
 */
public interface IntExpParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link IntExpParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(IntExpParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(IntExpParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link IntExpParser#variable_declaration}.
	 * @param ctx the parse tree
	 */
	void enterVariable_declaration(IntExpParser.Variable_declarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#variable_declaration}.
	 * @param ctx the parse tree
	 */
	void exitVariable_declaration(IntExpParser.Variable_declarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link IntExpParser#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(IntExpParser.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(IntExpParser.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link IntExpParser#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(IntExpParser.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(IntExpParser.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link IntExpParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(IntExpParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(IntExpParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link IntExpParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(IntExpParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link IntExpParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(IntExpParser.ExpressionContext ctx);
}