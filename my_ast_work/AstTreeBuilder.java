
package org.example.analyzer;

import com.github.javaparser.ast.Node;
import org.example.model.NodeInfo;

public class AstTreeBuilder {

    public NodeInfo build(Node node) {

        NodeInfo result = new NodeInfo(
                node.getClass().getSimpleName(),
                node.toString()
        );

        for (Node child : node.getChildNodes()) {
            result.addChild(build(child));
        }

        return result;
    }
}
