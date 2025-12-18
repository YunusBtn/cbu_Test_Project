package com.humanorai.controller;

import com.humanorai.dto.AnalyzeRequest;
import com.humanorai.dto.AnalyzeResponse;
import com.humanorai.service.MLIntegrationService;
import com.humanorai.service.DataCleaningService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TextAnalysisController {

    private final MLIntegrationService mlService;
    private final DataCleaningService cleaningService;

    public TextAnalysisController(MLIntegrationService mlService, DataCleaningService cleaningService) {
        this.mlService = mlService;
        this.cleaningService = cleaningService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalyzeResponse> analyzeText(@Valid @RequestBody AnalyzeRequest request) {
        // Metni temizle
        String cleanedText = cleaningService.cleanText(request.getText());

        // ML servisinden tahmin al
        Map<String, Object> mlResponse = mlService.getPrediction(cleanedText);

        // Response oluştur
        String prediction = (String) mlResponse.getOrDefault("prediction", "Unknown");
        Double confidence = ((Number) mlResponse.getOrDefault("confidence", 0.0)).doubleValue();
        String modelName = (String) mlResponse.getOrDefault("model", request.getModelType());

        AnalyzeResponse response = new AnalyzeResponse(prediction, confidence, modelName);
        response.setProcessedText(cleanedText.substring(0, Math.min(cleanedText.length(), 100)) + "...");

        return ResponseEntity.ok(response);
    }
}