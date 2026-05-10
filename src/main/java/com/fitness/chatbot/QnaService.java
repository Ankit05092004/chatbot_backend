package com.fitness.chatbot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class QnaService {
    @Value("${gemini.api.url}")
    private String gemniApiUrl;

    @Value("${gemini.api.key}")
    private String gemniApiKey;

    private final WebClient webClient;

    // Spring will now find this Builder once the WebFlux dependency is added
    public QnaService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String getAnswer(String question) {
        Map<String, Object> requestbody = Map.of("contents", new Object[]{
                Map.of("parts", new Object[]{
                        Map.of("text", question)
                })
        });

        GeminiResponse response =webClient.post()
                .uri(gemniApiUrl)
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", gemniApiKey)
                .bodyValue(requestbody)
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .block();
        return response.candidates[0].content.parts[0].text;
    }
}