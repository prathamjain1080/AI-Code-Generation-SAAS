package com.projects.lovable_clone.service.impl;

import com.projects.lovable_clone.llm.tools.CodeGenerationTools;
import com.projects.lovable_clone.service.AiToolTestService;
import com.projects.lovable_clone.service.ProjectFileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AiToolTestServiceImpl implements AiToolTestService {

    private final ChatClient chatClient;
    private final ProjectFileService projectFileService;

    @Override
    public String testReadFileTool() {

        Long projectId = 3L;

        CodeGenerationTools tools =
                new CodeGenerationTools(projectFileService, projectId);

        // Debug: verify that Spring AI recognizes the @Tool method
        ToolCallback[] callbacks = ToolCallbacks.from(tools);

        for (ToolCallback callback : callbacks) {
            log.info("REGISTERED TOOL: {}", callback.getToolDefinition());
        }

        return chatClient.prompt()
                .user("""
                        Use the read_files tool to read the file:
                        src/App.tsx

                        After reading the file, briefly tell me what the file contains.
                        """)
                .tools(tools)
                .call()
                .content();
    }
}