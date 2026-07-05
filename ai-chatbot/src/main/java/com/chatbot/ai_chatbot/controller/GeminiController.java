package com.chatbot.ai_chatbot.controller;

import com.chatbot.ai_chatbot.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping
    public GeminiResponse ask(@RequestBody GeminiRequest request) {
        System.out.println("========== GEMINI CONTROLLER HIT ==========");
        String reply = geminiService.askGemini(request.getMessage());
        return new GeminiResponse(reply);
    }

    // Simple inner classes for request/response shape
    public static class GeminiRequest {
        private String message;

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class GeminiResponse {
        private String reply;

        public GeminiResponse(String reply) {
            this.reply = reply;
        }

        public String getReply() {
            return reply;
        }

        public void setReply(String reply) {
            this.reply = reply;
        }
    }
}