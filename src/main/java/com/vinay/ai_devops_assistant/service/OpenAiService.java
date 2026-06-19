package com.vinay.ai_devops_assistant.service;

import com.vinay.ai_devops_assistant.dto.openai.Message;
import com.vinay.ai_devops_assistant.dto.openai.OpenAiRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import org.springframework.http.HttpHeaders;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    private final WebClient openAiWebClient;

    @Value("${openai.api.key}")
    private String apiKey;

    public String analyzeLogs(String logs){

        String prompt = """
                You are a Senior Devops Engineer.
                
                Analyze the Jenkins logs below.
                
                Provide:
                1. Failure Category
                2. Root Cause
                3. Suggested Fix
                4. Summary
                
                Logs:
                """ + logs;

        OpenAiRequest request =
                OpenAiRequest.builder()
                        .model("gpt-4o-mini")
                        .messages(List.of(
                                Message.builder()
                                        .role("user")
                                        .content(prompt)
                                        .build()
                        ))
                        .build();

        return openAiWebClient
                .post()
                .header(HttpHeaders.AUTHORIZATION,
                        "Bearer " + apiKey)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
