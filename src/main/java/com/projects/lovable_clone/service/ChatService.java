package com.projects.lovable_clone.service;

import com.projects.lovable_clone.dto.chat.ChatResponseCustom;

import java.util.List;

public interface ChatService {

    List<ChatResponseCustom> getProjectChatHistory(Long projectId);
}
