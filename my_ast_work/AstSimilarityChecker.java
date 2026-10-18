package org.example.analyzer;

import org.example.model.NodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AstSimilarityChecker {

    public double calculateSimilarity(NodeInfo tree1, NodeInfo tree2) {

        List<String> features1 = new ArrayList<>();
        List<String> features2 = new ArrayList<>();

        collectFeatures(tree1, features1);
        collectFeatures(tree2, features2);

        if (features1.isEmpty() && features2.isEmpty()) {
            return 100.0;
        }

        int common = 0;
        List<String> remaining = new ArrayList<>(features2);

        for (String feature : features1) {
            if (remaining.remove(feature)) {
                common++;
            }
        }

        int total = features1.size() + features2.size();

        return (2.0 * common / total) * 100.0;
    }

    private void collectFeatures(NodeInfo node, List<String> features) {

        features.add(node.getType());

        for (NodeInfo child : node.getChildren()) {
            collectFeatures(child, features);
        }
    }
}