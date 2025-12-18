package com.humanorai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AnalyzeRequest {
    @NotBlank(message = "Text is required")
    @Size(min = 10, max = 10000, message = "Text must be between 10 and 10000 characters")
    private String text;

    private String modelType = "default";


    public AnalyzeRequest() {}

    public AnalyzeRequest(String text, String modelType) {
        this.text = text;
        this.modelType = modelType;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getModelType() { return modelType; }
    public void setModelType(String modelType) { this.modelType = modelType; }
}