package com.humanorai.controller;

import com.humanorai.service.MLIntegrationService;
import com.humanorai.service.DataCleaningService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TextAnalysisController.class)
public class TextAnalysisControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MLIntegrationService mlService;

    @MockBean
    private DataCleaningService cleaningService;

    @BeforeEach
    void setUp() {
        when(cleaningService.cleanText(anyString())).thenReturn("cleaned text");
    }

    @Test
    void testAnalyzeText_Success() throws Exception {
        // Mock ML service response
        Map<String, Object> mlResponse = new HashMap<>();
        mlResponse.put("prediction", "Human");
        mlResponse.put("confidence", 0.85);
        mlResponse.put("model", "CNN");

        when(mlService.getPrediction(anyString())).thenReturn(mlResponse);

        mockMvc.perform(post("/api/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"This is a sample text for testing purposes. It should be long enough to pass validation.\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prediction").value("Human"))
                .andExpect(jsonPath("$.confidence").value(0.85))
                .andExpect(jsonPath("$.modelName").value("CNN"));
    }

    @Test
    void testAnalyzeText_EmptyText() throws Exception {
        mockMvc.perform(post("/api/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testAnalyzeText_ShortText() throws Exception {
        mockMvc.perform(post("/api/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"short\"}"))
                .andExpect(status().isBadRequest());
    }
}