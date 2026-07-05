package com.chatbot.ai_chatbot.service;

import com.chatbot.ai_chatbot.dto.gemini.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class GeminiService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public GeminiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String askGemini(String question) {

        Part part = new Part(question);
        Content content = new Content(List.of(part));

        GeminiRequest request = new GeminiRequest();
        request.setContents(List.of(content));

        GeminiResponse response = webClient.post()
                .uri(apiUrl + "?key=" + apiKey)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .block();

        if (response != null &&
                response.getCandidates() != null &&
                !response.getCandidates().isEmpty()) {

            return response.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();
        }

        return "Sorry, I couldn't generate a response.";
    }
}