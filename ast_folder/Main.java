
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    public static LogicRepresentation extractRepresentation(String filePath)
            throws FileNotFoundException {

        File file = new File(filePath);
        CompilationUnit cu = StaticJavaParser.parse(file);

        LogicRepresentation rep = new LogicRepresentation();
        Normalize normalizer = new Normalize();

        ASTvisitor visitor = new ASTvisitor(rep, normalizer);
        visitor.visit(cu, null);

        return rep;
    }

    public static void main(String[] args) {
        try {
            LogicRepresentation a = extractRepresentation("ast_folder/SampleCode.java");

            LogicRepresentation b = extractRepresentation("ast_folder/SampleCode2.java");

            // Calculate individual similarity scores
            SimilarityStrategy operation = new OperationSimilarity();
            SimilarityStrategy dataFlow = new DataFlowSimilarity();
            SimilarityStrategy controlFlow = new ControlFlowSimilarity();
            SimilarityStrategy structural = new StructuralSimilarity();
            SimilarityStrategy logic = new LogicSimilarity();

            double operationScore = operation.calculate(a, b);
            double dataFlowScore = dataFlow.calculate(a, b);
            double controlFlowScore = controlFlow.calculate(a, b);
            double structuralScore = structural.calculate(a, b);
            double logicScore = logic.calculate(a, b);

            // Calculate the combined score

            // Display results

            SimilarityEngine engine = new SimilarityEngine();

            AnalysisResult result = engine.analyze(a, b);

            System.out.println("===== SIMILARITY RESULTS =====");
            System.out.printf("Operation Similarity: %.2f%%%n",
                    result.getOperationSimilarity() * 100);

            System.out.printf("Data Flow Similarity: %.2f%%%n",
                    result.getDataFlowSimilarity() * 100);

            System.out.printf("Control Flow Similarity: %.2f%%%n",
                    result.getControlFlowSimilarity() * 100);

            System.out.printf("Structural Similarity: %.2f%%%n",
                    result.getStructuralSimilarity() * 100);

            System.out.printf("Logic Similarity: %.2f%%%n",
                    result.getLogicSimilarity() * 100);

            System.out.printf("Final Similarity: %.2f%%%n",
                    result.getOverallSimilarity() * 100);

        } catch (FileNotFoundException e) {
            System.out.println("Source file not found: " + e.getMessage());
        }
    }
}
