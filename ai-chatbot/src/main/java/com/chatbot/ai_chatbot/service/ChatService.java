package com.chatbot.ai_chatbot.service;

import com.chatbot.ai_chatbot.dto.ChatResponse;
import com.chatbot.ai_chatbot.entity.ChatHistory;
import com.chatbot.ai_chatbot.entity.KnowledgeBase;
import com.chatbot.ai_chatbot.repository.ChatHistoryRepository;
import com.chatbot.ai_chatbot.repository.KnowledgeBaseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ChatService {

    private final KnowledgeBaseRepository knowledgeBaseRepository;
    private final ChatHistoryRepository chatHistoryRepository;
    private final GeminiService geminiService;

    public ChatService(KnowledgeBaseRepository knowledgeBaseRepository,
                       ChatHistoryRepository chatHistoryRepository,
                       GeminiService geminiService) {

        this.knowledgeBaseRepository = knowledgeBaseRepository;
        this.chatHistoryRepository = chatHistoryRepository;
        this.geminiService = geminiService;
    }

    public ChatResponse getReply(String message) {

        if (message == null || message.trim().isEmpty()) {
            return new ChatResponse("Please enter a message.");
        }

        String userMessage = message.trim();
        String botReply;

        Optional<KnowledgeBase> knowledge =
                knowledgeBaseRepository.findByQuestionIgnoreCase(userMessage);

        if (knowledge.isPresent()) {

            botReply = knowledge.get().getAnswer();

        } else {

            // Call Gemini if answer is not in the database
            botReply = geminiService.askGemini(userMessage);
        }

        ChatHistory chatHistory = ChatHistory.builder()
                .question(userMessage)
                .answer(botReply)
                .createdAt(LocalDateTime.now())
                .build();

        chatHistoryRepository.save(chatHistory);

        return new ChatResponse(botReply);
    }
}