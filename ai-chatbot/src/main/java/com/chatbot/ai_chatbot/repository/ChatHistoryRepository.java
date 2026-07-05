package com.chatbot.ai_chatbot.repository;

import com.chatbot.ai_chatbot.entity.ChatHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findAllByOrderByCreatedAtDesc();
}