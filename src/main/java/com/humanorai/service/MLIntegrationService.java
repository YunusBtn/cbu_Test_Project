package com.humanorai.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.*;

@Service
public class MLIntegrationService {

    private final String PYTHON_ENDPOINT = "http://localhost:5000/predict";
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Python ML servisine tahmin isteği gönderir
     */
    public Map<String, Object> getPrediction(String text) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("text", text);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    PYTHON_ENDPOINT, entity, Map.class);

            return response.getBody();
        } catch (RestClientException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "ML Service unavailable");
            errorResponse.put("message", e.getMessage());
            return errorResponse;
        }
    }

    /**
     * Çoklu model tahminleri alır
     */
    public Map<String, Object> getMultiModelPrediction(String text, List<String> models) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("text", text);
            requestBody.put("models", models);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(
                    PYTHON_ENDPOINT + "/multi", entity, Map.class);

            return response.getBody();
        } catch (RestClientException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "ML Service unavailable");
            errorResponse.put("message", e.getMessage());
            return errorResponse;
        }
    }
}