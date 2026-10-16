import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            
            File file = new File("SampleCode.java");
            CompilationUnit cu = StaticJavaParser.parse(file);

            
            LogicRepresentation rep = new LogicRepresentation();
            Normalize normalizer = new Normalize();

          
            ASTvisitor visitor = new ASTvisitor(rep, normalizer);
            visitor.visit(cu, null);

            
            System.out.println("=== EXTRACTED PATTERNS ===");
            System.out.println(rep.getPatterns());

            System.out.println("==VARIABLES==");
            System.out.println(rep.getVariables());

          


            System.out.println("\n=== DATA FLOW ===");
            for (DataFlow cf : rep.getDataflows()) {
                System.out.println(cf.getFrom() + " --" + cf.getOperation() + "--> " + cf.getTo());
            }


            System.out.println("\n=== CONTROL FLOW RELATIONS (Nesting Check) ===");
            for (ControlFlowRelation cf : rep.getControlflows()) {
                System.out.println(cf.getFrom() + " --" + cf.getRelation() + "--> " + cf.getTo());
            }

            System.out.println("\n=== CONDITIONS ===");
            System.out.println(rep.getConditions());

            System.out.println("\n=== OPERATIONS & OUTPUTS ===");
            System.out.println(rep.getOperations());
            System.out.println(rep.getOutputs());

        } catch (FileNotFoundException e) {
            System.out.println("Test file not found: " + e.getMessage());
        }
    }
}