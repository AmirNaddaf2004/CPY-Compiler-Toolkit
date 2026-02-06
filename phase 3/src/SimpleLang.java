import main.ast.nodes.Program;
import main.convertor.Convertor;
import main.grammar.SimpleLangLexer;
import main.grammar.SimpleLangParser;
import main.visitor.*;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.IOException;

public class SimpleLang {
    public static void main(String[] args) throws IOException {
        Convertor convertor = new Convertor(args[0]);
//        Convertor convertor = new Convertor("E:\\university\\term 6\\Compiler\\Project phase 3\\phase-3-ce-AmirNaddaf2004\\samples\\sample1.sl");
//        System.out.print(convertor.converted);
        CharStream reader = CharStreams.fromString(convertor.converted);
        SimpleLangLexer simpleLangLexer = new SimpleLangLexer(reader);
        CommonTokenStream tokens = new CommonTokenStream(simpleLangLexer);
        SimpleLangParser flParser = new SimpleLangParser(tokens);
        Program program = flParser.program().programRet;
        System.out.println();
 

        VulnVisitor my_vulnVisitor = new VulnVisitor();
        my_vulnVisitor.visit(program);

        VulnChecker my_vulnChecker = new VulnChecker(my_vulnVisitor.symbolTableMain);
        my_vulnChecker.visit(program);

//        System.out.println("Program terminated");
        TypeChecker my_typeChecker = new TypeChecker(my_vulnVisitor.symbolTableMain);
        my_typeChecker.visit(program);

//        boolean needChange = true;
//        if (my_vulnVisitor.noError) {
//            while(needChange) {
//                OptMain my_opt_main = new OptMain(my_name_analyzer.symbolTableMain);
//                my_opt_main.visit(program);
//                my_name_analyzer.visit(program);
//                needChange = my_opt_main.changed;
//            }

//            TestVisitor my_visitor = new TestVisitor();
//            my_visitor.visit(program);
//        }
    }
}