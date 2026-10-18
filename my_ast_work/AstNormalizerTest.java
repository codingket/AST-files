package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import org.example.analyzer.AstNormalizer;
import org.example.analyzer.AstTreeBuilder;
import org.example.model.NodeInfo;

public class AstNormalizerTest {

    public static void main(String[] args) {

        String sourceCode = """
                class Demo {
                    int calculate(int x, int y) {
                        int sum = x + y;

                        if (sum > 10) {
                            return sum;
                        }

                        return 0;
                    }
                }
                """;

        // Parse the Java source code
        CompilationUnit cu =
                StaticJavaParser.parse(sourceCode);

        // Build the AST tree
        AstTreeBuilder treeBuilder = new AstTreeBuilder();
        NodeInfo originalTree = treeBuilder.build(cu);

        // Normalize the AST tree
        AstNormalizer normalizer = new AstNormalizer();
        NodeInfo normalizedTree = normalizer.normalize(originalTree);

        // Display the original and normalized trees
        System.out.println("Original AST Tree:");
        printTree(originalTree, 0);

        System.out.println("\nNormalized AST Tree:");
        printTree(normalizedTree, 0);

        System.out.println("\nNormalization test completed!");
    }

    private static void printTree(NodeInfo node, int level) {

        System.out.println(
                "  ".repeat(level)
                        + node.getType()
                        + ": "
                        + shorten(node.getCode())
        );

        for (NodeInfo child : node.getChildren()) {
            printTree(child, level + 1);
        }
    }

    private static String shorten(String code) {

        code = code.replace("\n", " ").replace("\r", " ");

        if (code.length() > 80) {
            return code.substring(0, 77) + "...";
        }

        return code;
    }
}