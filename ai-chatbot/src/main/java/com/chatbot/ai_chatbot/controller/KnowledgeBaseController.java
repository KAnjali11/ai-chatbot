package com.chatbot.ai_chatbot.controller;

import com.chatbot.ai_chatbot.dto.KnowledgeBaseDTO;
import com.chatbot.ai_chatbot.entity.KnowledgeBase;
import com.chatbot.ai_chatbot.service.KnowledgeBaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
@CrossOrigin(origins = "*")
public class KnowledgeBaseController {

    private final KnowledgeBaseService service;

    public KnowledgeBaseController(KnowledgeBaseService service) {
        this.service = service;
    }

    @PostMapping
    public KnowledgeBase addKnowledge(@RequestBody KnowledgeBaseDTO dto) {
        return service.addKnowledge(dto);
    }

    @GetMapping
    public List<KnowledgeBase> getAllKnowledge() {
        return service.getAllKnowledge();
    }

    @GetMapping("/{id}")
    public KnowledgeBase getKnowledgeById(@PathVariable Long id) {
        return service.getKnowledgeById(id);
    }

    @PutMapping("/{id}")
    public KnowledgeBase updateKnowledge(@PathVariable Long id,
                                         @RequestBody KnowledgeBaseDTO dto) {
        return service.updateKnowledge(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteKnowledge(@PathVariable Long id) {
        service.deleteKnowledge(id);
        return "Knowledge deleted successfully.";
    }
}