
package com.humanorai.dto;

public class AnalyzeResponse {
    private String prediction; // "Human" or "AI"
    private Double confidence; // 0.0 - 1.0
    private String modelName;
    private String processedText;

    public AnalyzeResponse(String prediction, Double confidence, String modelName) {
        this.prediction = prediction;
        this.confidence = confidence;
        this.modelName = modelName;
    }


    public String getPrediction() { return prediction; }
    public void setPrediction(String prediction) { this.prediction = prediction; }
    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }
    public String getProcessedText() { return processedText; }
    public void setProcessedText(String processedText) { this.processedText = processedText; }
}