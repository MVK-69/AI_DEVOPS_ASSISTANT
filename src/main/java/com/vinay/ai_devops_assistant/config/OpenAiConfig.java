package com.vinay.ai_devops_assistant.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class OpenAiConfig {

    @Value("${openai.url}")
    private String openAiUrl;

    @Bean
    public WebClient openAiWebClient() {

        return WebClient.builder()
                .baseUrl(openAiUrl)
                .build();
    }
}
