package com.chatbot.ai_chatbot.controller;

import com.chatbot.ai_chatbot.dto.ChatRequest;
import com.chatbot.ai_chatbot.dto.ChatResponse;
import com.chatbot.ai_chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return chatService.getReply(request.getMessage());
    }
}