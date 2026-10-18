
import com.github.javaparser.ast.CompilationUnit;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;

public class Main {

    
    private static final CodeAnalyzer analyzer = new CodeAnalyzer();

   
    public static LogicRepresentation extractRepresentation(String filePath)
            throws FileNotFoundException {

        String sourceCode;
        try {
            sourceCode = Files.readString(Paths.get(filePath));
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(filePath + " (No such file)");
        } catch (IOException e) {
            throw new FileNotFoundException(filePath + " (" + e.getMessage() + ")");
        }

        return extractRepresentationFromSource(sourceCode);
    }

    public static LogicRepresentation extractRepresentationFromSource(String sourceCode) {

        CompilationUnit cu = analyzer.parse(sourceCode);

        LogicRepresentation rep = new LogicRepresentation();
        Normalize normalizer = new Normalize();

        ASTvisitor visitor = new ASTvisitor(rep, normalizer);
        visitor.visit(cu, null);

        return rep;
    }

    public static void main(String[] args) {
        try {
          
       
            String pathA = args.length >= 2 ? args[0] : "ast_folder/SampleCode.java";
            String pathB = args.length >= 2 ? args[1] : "ast_folder/SampleCode2.java";

            LogicRepresentation a = extractRepresentation(pathA);

            LogicRepresentation b = extractRepresentation(pathB);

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
        } catch (IllegalArgumentException e) {
            // empty file or code that is not valid Java 
            System.out.println("Could not analyse the source code: " + e.getMessage());
        }
    }
}
