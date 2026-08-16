package com.projects.lovable_clone.controller;

import com.projects.lovable_clone.service.AiToolTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test/tools")
@RequiredArgsConstructor
public class AiToolTestController {

    private final AiToolTestService aiToolTestService;

    @GetMapping("/read-file")
    public String testReadFile() {
        return aiToolTestService.testReadFileTool();
    }
}