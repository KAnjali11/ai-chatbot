package com.chatbot.ai_chatbot.dto.gemini;

import lombok.Data;

import java.util.List;

@Data
public class GeminiRequest {

    private List<Content> contents;

}
