package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import org.example.analyzer.AstNormalizer;
import org.example.analyzer.AstSimilarityChecker;
import org.example.analyzer.AstTreeBuilder;
import org.example.model.NodeInfo;

public class AstSimilarityCheckerTest {

    public static void main(String[] args) {

        String code1 = """
                class Demo {
                    int add(int x, int y) {
                        return x + y;
                    }
                }
                """;

        String code2 = """
                class Demo {
                    int add(int a, int b) {
                        return a + b;
                    }
                }
                """;

        AstTreeBuilder builder = new AstTreeBuilder();
        AstNormalizer normalizer = new AstNormalizer();

        CompilationUnit cu1 = StaticJavaParser.parse(code1);
        CompilationUnit cu2 = StaticJavaParser.parse(code2);

        NodeInfo tree1 = normalizer.normalize(builder.build(cu1));
        NodeInfo tree2 = normalizer.normalize(builder.build(cu2));

        AstSimilarityChecker checker = new AstSimilarityChecker();

        double similarity =
                checker.calculateSimilarity(tree1, tree2);

        System.out.printf("Structural similarity: %.2f%%%n", similarity);
    }
}