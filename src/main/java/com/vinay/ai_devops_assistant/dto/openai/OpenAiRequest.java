package com.vinay.ai_devops_assistant.dto.openai;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpenAiRequest {

    private String model;
    private List<Message> messages;
}
