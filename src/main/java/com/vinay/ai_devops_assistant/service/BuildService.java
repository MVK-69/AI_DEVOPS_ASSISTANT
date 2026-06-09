package com.vinay.ai_devops_assistant.service;

import com.vinay.ai_devops_assistant.entity.BuildExecution;
import com.vinay.ai_devops_assistant.repository.BuildExecutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuildService {

    private final BuildExecutionRepository buildExecutionRepository;

    public BuildExecution save(BuildExecution buildExecution){
        return buildExecutionRepository.save(buildExecution);
    }
}
