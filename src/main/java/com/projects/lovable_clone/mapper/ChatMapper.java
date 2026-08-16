package com.projects.lovable_clone.mapper;

import com.projects.lovable_clone.dto.chat.ChatResponseCustom;
import com.projects.lovable_clone.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    List<ChatResponseCustom> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
