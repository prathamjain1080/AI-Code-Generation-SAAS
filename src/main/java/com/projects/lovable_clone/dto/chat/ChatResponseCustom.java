package com.projects.lovable_clone.dto.chat;

import com.projects.lovable_clone.entity.ChatEvent;
import com.projects.lovable_clone.entity.ChatSession;
import com.projects.lovable_clone.enums.MessageRole;


import java.time.Instant;
import java.util.List;

public record ChatResponseCustom(
        Long id,
        ChatSession chatSession,
        MessageRole role, // User, Assistant
        List<ChatEvent> events,
        String content,
        Integer tokensUsed,
        Instant createdAt
) {
}
