

package org.example;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;

public class javaparser {
    public static void main(String[] args) {

        String code = "class Test { int x = 10; }";

        CompilationUnit cu = StaticJavaParser.parse(code);

        System.out.println("Parsing successful!");
        System.out.println(cu);
    }
}

