package com.chatbot.ai_chatbot.repository;

import com.chatbot.ai_chatbot.entity.KnowledgeBase;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KnowledgeBaseRepository extends JpaRepository<KnowledgeBase, Long> {

    Optional<KnowledgeBase> findByQuestionIgnoreCase(String question);

}