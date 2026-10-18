
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;

public class CodeAnalyzer {

    private final AstTreeBuilder treeBuilder = new AstTreeBuilder();

    public CompilationUnit parse(String sourceCode) {

        if (sourceCode == null || sourceCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Java source code must not be empty."
            );
        }

        try {
            return StaticJavaParser.parse(sourceCode);

        } catch (ParseProblemException e) {
            throw new IllegalArgumentException(
                    "Invalid Java source code.", e
            );
        }
    }

    public NodeInfo analyze(String sourceCode) {
        return treeBuilder.build(parse(sourceCode));
    }
}
