package com.humanorai.controller;

import com.humanorai.service.MLIntegrationService;
import com.humanorai.service.DataCleaningService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/predictions")
@CrossOrigin(origins = "*")
public class PredictionController {

    private final MLIntegrationService mlService;
    private final DataCleaningService cleaningService;

    public PredictionController(MLIntegrationService mlService, DataCleaningService cleaningService) {
        this.mlService = mlService;
        this.cleaningService = cleaningService;
    }

    @PostMapping("/predict")
    public ResponseEntity<Map<String, Object>> predict(@RequestBody Map<String, String> request) {
        String text = request.get("text");

        if (text == null || text.trim().isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Text is required");
            return ResponseEntity.badRequest().body(response);
        }

        // Metni temizle
        String cleanedText = cleaningService.cleanText(text);

        // ML servisinden tahmin al
        Map<String, Object> prediction = mlService.getPrediction(cleanedText);

        return ResponseEntity.ok(prediction);
    }

    @PostMapping("/predict/multi")
    public ResponseEntity<Map<String, Object>> predictMultiModel(@RequestBody Map<String, Object> request) {
        String text = (String) request.get("text");
        List<String> models = (List<String>) request.get("models");

        if (text == null || text.trim().isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Text is required");
            return ResponseEntity.badRequest().body(response);
        }

        if (models == null || models.isEmpty()) {
            models = Arrays.asList("LR", "CNN", "LSTM");
        }

        // Metni temizle
        String cleanedText = cleaningService.cleanText(text);

        // ML servisinden çoklu model tahminleri al
        Map<String, Object> predictions = mlService.getMultiModelPrediction(cleanedText, models);

        return ResponseEntity.ok(predictions);
    }
}