
public class AnalysisResult {

    private double structuralSimilarity;
    private double controlFlowSimilarity;
    private double dataFlowSimilarity;
    private double operationSimilarity;
    private double logicSimilarity;
    private double overallSimilarity;

    public AnalysisResult(
            double structuralSimilarity,
            double controlFlowSimilarity,
            double dataFlowSimilarity,
            double operationSimilarity,
            double logicSimilarity,
            double overallSimilarity) {

        this.structuralSimilarity = structuralSimilarity;
        this.controlFlowSimilarity = controlFlowSimilarity;
        this.dataFlowSimilarity = dataFlowSimilarity;
        this.operationSimilarity = operationSimilarity;
        this.logicSimilarity = logicSimilarity;
        this.overallSimilarity = overallSimilarity;
    }

    public double getStructuralSimilarity() {
        return structuralSimilarity;
    }

    public double getControlFlowSimilarity() {
        return controlFlowSimilarity;
    }

    public double getDataFlowSimilarity() {
        return dataFlowSimilarity;
    }

    public double getOperationSimilarity() {
        return operationSimilarity;
    }

    public double getLogicSimilarity() {
        return logicSimilarity;
    }

    public double getOverallSimilarity() {
        return overallSimilarity;
    }
}
