// AmbiguityVisitor.java
//
// Requires ANTLR4-generated classes from a grammar named "INTEXP".
// (Anasint. INTEXPBaseVisitor, etc.)
// Usage: create the parser, get its token stream, construct this visitor
// with the token stream, then call visitor.visit(programContext).

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.*;
import java.util.stream.*;

public class Anasem extends AnasintBaseVisitor<Void> {

    // token stream (used to pretty-print the original expression text)
    private final TokenStream tokens;

    // set of variable names that are already known to be initialized (assigned a non-ambiguous integer)
    private final Set<String> initialized = new HashSet<>();

    // instruction counter (1-based) while scanning instructions in order
    private int instructionIndex = 0;

    public Anasem(TokenStream tokens) {
        this.tokens = tokens;
    }

    // Start by visiting the program (optional - visitor will still work if you call visit on program)
    @Override
    public Void visitProgram(Anasint.ProgramContext ctx) {
        // ensure we first visit variable declarations (no initialization implied there)
        visit(ctx.variable_declaration());
        // then visit instructions (we override visitInstructions to process assignments in order)
        visit(ctx.instructions());
        return null;
    }

    // We override instructions to process assignments sequentially, maintaining instructionIndex.
    @Override
    public Void visitInstructions(Anasint.InstructionsContext ctx) {
        instructionIndex = 0;
        // ctx.assignment() returns a list of assignment contexts (may be empty)
        for (Anasint.AssignmentContext actx : ctx.assignment()) {
            instructionIndex++;
            processAssignment(actx);
        }
        return null;
    }

    // helper to process each assignment in order
    private void processAssignment(Anasint.AssignmentContext ctx) {
        String lhs = ctx.IDENT().getText(); // left-hand variable name
        Anasint.ExpressionContext expr = ctx.expression();

        boolean ambiguous = expressionContainsAmbiguousVariable(expr);

        // Pretty-print the RHS expression using the original token stream to preserve spacing
        String rhsText;
        try {
            rhsText = tokens.getText(expr);
        } catch (Exception e) {
            // fallback
            rhsText = expr.getText();
        }

        if (ambiguous) {
            System.out.printf("Assignment %s = %s is ambiguous (Instruction %d).%n",
                    lhs, rhsText, instructionIndex);
            // Do NOT mark lhs as initialized (since the assignment depends on ambiguous var)
        } else {
            // assignment is not ambiguous -> mark lhs as initialized for later instructions
            initialized.add(lhs);
        }
    }

    // Determine whether an expression contains any ambiguous variable (i.e., a plain IDENT
    // that is not yet initialized and not a pre-assigned IDENT()).
    private boolean expressionContainsAmbiguousVariable(Anasint.ExpressionContext ctx) {
        // Base cases
        if (ctx == null) return false;

        // If expression is a NUMBER => not ambiguous
        if (ctx.NUMBER() != null) {
            return false;
        }

        // If expression is IDENT followed by parentheses -> pre-assigned variable form IDENT()
        // These are always considered initialized (initialized to zero as per spec).
        if (ctx.IDENT() != null && ctx.OPENPARENTHESIS() != null && ctx.CLOSEDPARENTHESIS() != null) {
            return false; // pre-assigned variable, treated as initialized
        }

        // If expression is plain IDENT (no parentheses)
        if (ctx.IDENT() != null && ctx.OPENPARENTHESIS() == null) {
            String name = ctx.IDENT().getText();
            // ambiguous if not in initialized set
            return !initialized.contains(name);
        }

        // If expression is parenthesized, it will have a single sub-expression
        if (ctx.expression().size() == 1) {
            return expressionContainsAmbiguousVariable(ctx.expression(0));
        }

        // If expression is binary (e.g., left op right), check both sides.
        if (ctx.expression().size() == 2) {
            return expressionContainsAmbiguousVariable(ctx.expression(0))
                    || expressionContainsAmbiguousVariable(ctx.expression(1));
        }

        // Fallback: check any child expression nodes defensively
        for (Anasint.ExpressionContext child : ctx.expression()) {
            if (expressionContainsAmbiguousVariable(child)) return true;
        }
        return false;
    }

    // We don't need to override visitAssignment since we handle assignments explicitly in visitInstructions.
    // Still, to be safe if other code calls visit on an assignment node directly, make it call processAssignment.
    @Override
    public Void visitAssignment(Anasint.AssignmentContext ctx) {
        // If the top-level visitor traversal uses this method directly, increment and process.
        // However, avoid double-counting if visitInstructions already called processAssignment.
        instructionIndex++;
        processAssignment(ctx);
        return null;
    }
}