package com.procureflow.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

// This service's ONLY job is: build a prompt from order data, call the LLM API,
// and hand back the plain text summary. No AI agents, no vector DB, no LangChain -
// just one HTTP call, like calling any other REST API.
@Service
public class AiSummaryService {

    private final RestTemplate restTemplate;

    // Read from the OPENAI_API_KEY environment variable at startup.
    // NEVER hardcode a real key here - see application.properties for how this is wired.
    @Value("${openai.api.key}")
    private String openAiApiKey;

    @Value("${openai.api.url}")
    private String openAiApiUrl;

    public AiSummaryService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String generateOrderSummary(String supplierName, String productName, Integer quantity,
                                        java.math.BigDecimal unitPrice, java.math.BigDecimal totalAmount,
                                        String status) {

        // Step 1: build a simple, plain-English prompt from the order data.
        String prompt = String.format(
                "Write a short, professional 1-2 sentence summary of this purchase order for a " +
                "procurement dashboard. Supplier: %s. Product: %s. Quantity: %d. Unit Price: %s. " +
                "Total Amount: %s. Status: %s.",
                supplierName, productName, quantity, unitPrice, totalAmount, status
        );

        // Step 2: build the HTTP request body in the shape the LLM API expects
        // (this example uses the OpenAI-style Chat Completions format).
        Map<String, Object> requestBody = Map.of(
                "model", "gpt-4o-mini",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "max_tokens", 150
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        // Step 3: call the LLM API.
        @SuppressWarnings("unchecked")
        ResponseEntity<Map<String, Object>> response =
                (ResponseEntity<Map<String, Object>>) (ResponseEntity<?>)
                        restTemplate.postForEntity(openAiApiUrl, request, Map.class);

        // Step 4: pull the generated text out of the response JSON.
        return extractSummary(response.getBody());
    }

    @SuppressWarnings("unchecked")
    private String extractSummary(Map<String, Object> body) {
        if (body == null) {
            return "AI summary unavailable at the moment.";
        }
        List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
        if (choices == null || choices.isEmpty()) {
            return "AI summary unavailable at the moment.";
        }
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
        return (String) message.get("content");
    }
}
