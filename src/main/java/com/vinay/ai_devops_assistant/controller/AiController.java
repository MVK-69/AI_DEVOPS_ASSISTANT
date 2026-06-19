package com.vinay.ai_devops_assistant.controller;

import com.vinay.ai_devops_assistant.service.OpenAiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final OpenAiService openAiService;
    @GetMapping("/analyze")
    public String analyzeLogs(){

        String sampleLogs = """
                [INFO] Building project
                
                [ERROR] package lombok does not exist
                
                [ERROR] BUILD FAILED
                """;

        return openAiService.analyzeLogs(sampleLogs);
    }
}
