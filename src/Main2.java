import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import javax.swing.*;
import java.util.Arrays;

public class Main2 {
    private static void mostrar_arbol_analisis(Anasint anasint,ParseTree tree){
        JFrame frame = new JFrame("Antlr ParseTree (intexp)");
        TreeViewer v = new TreeViewer(Arrays.asList(anasint.getRuleNames()),tree);
        JScrollPane panel = new JScrollPane(v);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(1000,300);
        frame.setVisible(true);

    }

    public static void main(String[] args) throws Exception{
        CharStream f = CharStreams.fromFileName(args[0]);
        Analex analex = new Analex(f);
        CommonTokenStream ts = new CommonTokenStream(analex);
        Anasint anasint = new Anasint(ts);
        ParseTree tree = anasint.program();

        mostrar_arbol_analisis(anasint,tree);  //to show parse tree

        Anasem2 anasem = new Anasem2();
        anasem.visit(tree);
        for(String msg:anasem.getMessages())
            System.out.println(msg);
    }
}
