package com.chatbot.ai_chatbot.service;

import com.chatbot.ai_chatbot.dto.KnowledgeBaseDTO;
import com.chatbot.ai_chatbot.entity.KnowledgeBase;
import com.chatbot.ai_chatbot.repository.KnowledgeBaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KnowledgeBaseService {

    private final KnowledgeBaseRepository repository;

    public KnowledgeBaseService(KnowledgeBaseRepository repository) {
        this.repository = repository;
    }

    // Add Knowledge
    public KnowledgeBase addKnowledge(KnowledgeBaseDTO dto) {

        KnowledgeBase knowledge = KnowledgeBase.builder()
                .question(dto.getQuestion())
                .answer(dto.getAnswer())
                .category(dto.getCategory())
                .keywords(dto.getKeywords())
                .build();

        return repository.save(knowledge);
    }

    // Get All
    public List<KnowledgeBase> getAllKnowledge() {
        return repository.findAll();
    }

    // Get By Id
    public KnowledgeBase getKnowledgeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Knowledge not found"));
    }

    // Update
    public KnowledgeBase updateKnowledge(Long id, KnowledgeBaseDTO dto) {

        KnowledgeBase knowledge = getKnowledgeById(id);

        knowledge.setQuestion(dto.getQuestion());
        knowledge.setAnswer(dto.getAnswer());
        knowledge.setCategory(dto.getCategory());
        knowledge.setKeywords(dto.getKeywords());

        return repository.save(knowledge);
    }

    // Delete
    public void deleteKnowledge(Long id) {
        repository.deleteById(id);
    }
}