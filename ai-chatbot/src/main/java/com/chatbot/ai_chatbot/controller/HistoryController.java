package com.chatbot.ai_chatbot.controller;

import com.chatbot.ai_chatbot.entity.ChatHistory;
import com.chatbot.ai_chatbot.repository.ChatHistoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@CrossOrigin(origins = "*")
public class HistoryController {

    private final ChatHistoryRepository repository;

    public HistoryController(ChatHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ChatHistory> getHistory() {
        return repository.findAllByOrderByCreatedAtDesc();
    }
}