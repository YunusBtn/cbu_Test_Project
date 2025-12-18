package com.humanorai. service;

import org.junit.jupiter.api.BeforeEach;
import org. junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org. mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework. http.HttpStatus;
import org.springframework. http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit. jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito. Mockito.*;

public class MLIntegrationServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private MLIntegrationService mlIntegrationService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetPrediction_Success() {
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("prediction", "HUMAN");
        mockResponse.put("confidence", 0.95);

        ResponseEntity<Map> responseEntity = new ResponseEntity<>(mockResponse, HttpStatus.OK);

        when(restTemplate.postForEntity(anyString(), any(), eq(Map.class)))
                .thenReturn(responseEntity);

        Map<String, Object> result = mlIntegrationService.getPrediction("Test text");

        assertNotNull(result);
        assertEquals("HUMAN", result.get("prediction"));
        assertEquals(0.95, result.get("confidence"));
    }

    @Test
    public void testGetPrediction_ServiceError() {
        ResponseEntity<Map> responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        when(restTemplate. postForEntity(anyString(), any(), eq(Map.class)))
                .thenReturn(responseEntity);

        assertThrows(RuntimeException.class, () -> {
            mlIntegrationService.getPrediction("Test text");
        });
    }

    @Test
    public void testGetMultiModelPrediction_Success() {
        Map<String, Object> cnnResponse = new HashMap<>();
        cnnResponse.put("prediction", "HUMAN");
        cnnResponse. put("confidence", 0.95);

        Map<String, Object> lstmResponse = new HashMap<>();
        lstmResponse.put("prediction", "AI");
        lstmResponse. put("confidence", 0.85);

        ResponseEntity<Map> cnnEntity = new ResponseEntity<>(cnnResponse, HttpStatus.OK);
        ResponseEntity<Map> lstmEntity = new ResponseEntity<>(lstmResponse, HttpStatus.OK);

        when(restTemplate.postForEntity(anyString(), any(), eq(Map.class)))
                .thenReturn(cnnEntity)
                .thenReturn(lstmEntity);

        List<String> models = Arrays.asList("CNN", "LSTM");
        Map<String, Object> results = mlIntegrationService.getMultiModelPrediction("Test text", models);

        assertNotNull(results);
        assertTrue(results.containsKey("CNN"));
        assertTrue(results.containsKey("LSTM"));
    }
}