
package org.example;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.BinaryExpr;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.stmt.IfStmt;
import com.github.javaparser.ast.stmt.ForStmt;
import com.github.javaparser.ast.stmt.WhileStmt;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import org.example.analyzer.AstNormalizer;
import org.example.analyzer.AstTreeBuilder;
import org.example.model.NodeInfo;

public class ASTInspectorTest {

    static class Inspector extends VoidVisitorAdapter<Void> {

        @Override
        public void visit(MethodDeclaration node, Void arg) {
            System.out.println("METHOD: " + node.getNameAsString());
            super.visit(node, arg);
        }
        @Override
        public void visit(Parameter node, Void arg) {
            System.out.println(
                    "PARAMETER: " + node.getNameAsString()
                            + ", TYPE: " + node.getType()
            );

            super.visit(node, arg);
        }
        @Override
        public void visit(ReturnStmt node, Void arg) {
            System.out.println("RETURN: " + node);

            super.visit(node, arg);
        }
        @Override
        public void visit(AssignExpr node, Void arg) {
            System.out.println(
                    "ASSIGNMENT: "
                            + node.getTarget()
                            + " " + node.getOperator()
                            + " " + node.getValue()
            );

            super.visit(node, arg);
        }
        @Override
        public void visit(BinaryExpr node, Void arg) {
            System.out.println(
                    "BINARY EXPRESSION: " + node
                            + " | OPERATOR: " + node.getOperator()
            );

            super.visit(node, arg);
        }
        @Override
        public void visit(VariableDeclarator node, Void arg) {
            System.out.println(
                    "VARIABLE: " + node.getNameAsString()
                            + ", TYPE: " + node.getType()
            );
            super.visit(node, arg);
        }


        @Override
        public void visit(IfStmt node, Void arg) {
            System.out.println("IF FOUND");

            System.out.println(
                    "CONDITION: " + node.getCondition()
            );

            System.out.println(
                    "THEN BRANCH: " + node.getThenStmt()
            );

            System.out.println(
                    "ELSE BRANCH: " + node.getElseStmt()
            );

            super.visit(node, arg);
        }


        @Override
        public void visit(ForStmt node, Void arg) {
            System.out.println("FOR LOOP FOUND");

            System.out.println(
                    "INITIALIZATION: " + node.getInitialization()
            );

            System.out.println(
                    "CONDITION: " + node.getCompare()
            );

            System.out.println(
                    "UPDATE: " + node.getUpdate()
            );

            System.out.println(
                    "BODY: " + node.getBody()
            );

            super.visit(node, arg);
        }


        @Override
        public void visit(WhileStmt node, Void arg) {
            System.out.println("WHILE LOOP: " + node);
            super.visit(node, arg);
        }
    }

    public static void main(String[] args) {

        String code = """
    class Demo {
        int calculate(int[] arr, int n) {
            int total = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] > 0) {
                    total = total + arr[i];
                }
            }

            return total;
        }
    }
    """;

        CompilationUnit cu = StaticJavaParser.parse(code);

        Inspector inspector = new Inspector();
        inspector.visit(cu, null);
    }


}
