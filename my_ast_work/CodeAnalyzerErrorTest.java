package org.example;

import org.example.analyzer.CodeAnalyzer;

public class CodeAnalyzerErrorTest {

    public static void main(String[] args) {

        CodeAnalyzer analyzer = new CodeAnalyzer();

        String invalidCode = """
            class Demo {
                int calculate( {
                    return 10;
                }
            }
            """;

        try {
            analyzer.analyze(invalidCode);
            System.out.println("Unexpected: invalid code was accepted.");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid code handled correctly.");
            System.out.println(e.getMessage());
        }
    }
}