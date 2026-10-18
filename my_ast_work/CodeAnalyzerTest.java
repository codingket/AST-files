package org.example;

import org.example.analyzer.CodeAnalyzer;
import org.example.model.NodeInfo;

public class CodeAnalyzerTest {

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

        CodeAnalyzer analyzer = new CodeAnalyzer();

        NodeInfo root = analyzer.analyze(sourceCode);

        System.out.println("Analysis successful!");
        System.out.println("Root node type: " + root.getType());
        System.out.println(
                "Number of root children: "
                        + root.getChildren().size()
        );
    }
}