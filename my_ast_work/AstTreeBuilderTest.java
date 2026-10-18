
package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import org.example.analyzer.AstTreeBuilder;
import org.example.model.NodeInfo;

public class AstTreeBuilderTest {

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

            void repeat(int n) {
                for (int i = 0; i < n; i++) {
                    System.out.println(i);
                }

                while (n > 0) {
                    n--;
                }
            }
        }
        """;

        CompilationUnit cu = StaticJavaParser.parse(sourceCode);

        AstTreeBuilder builder = new AstTreeBuilder();
        NodeInfo root = builder.build(cu);

        printTree(root, 0);
    }

    public static void printTree(NodeInfo node, int depth) {
        for (int i = 0; i < depth; i++) {
            System.out.print("  ");
        }

        System.out.println(node.getType() + ": " + shorten(node.getCode()));

        for (NodeInfo child : node.getChildren()) {
            printTree(child, depth + 1);
        }
    }

    private static String shorten(String code) {
        String oneLine = code.replace("\n", " ").replace("\r", " ");
        oneLine = oneLine.replaceAll("\\s+", " ").trim();

        if (oneLine.length() > 80) {
            return oneLine.substring(0, 77) + "...";
        }

        return oneLine;
    }
}
