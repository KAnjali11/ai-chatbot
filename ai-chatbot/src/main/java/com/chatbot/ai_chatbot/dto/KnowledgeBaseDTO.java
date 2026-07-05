package com.chatbot.ai_chatbot.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KnowledgeBaseDTO {

    private String question;
    private String answer;
    private String category;
    private String keywords;
}