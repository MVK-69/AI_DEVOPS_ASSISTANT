package com.vinay.ai_devops_assistant.controller;

import com.vinay.ai_devops_assistant.entity.BuildExecution;
import com.vinay.ai_devops_assistant.service.BuildService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/build")
@RequiredArgsConstructor
public class BuildController {

    private final BuildService buildService;

    @PostMapping("/sample")
    public BuildExecution createSampleBuild(){

        BuildExecution build = BuildExecution.builder()
                .jobName("payment-service")
                .buildNumber(1)
                .status("FAILED")
                .logs("Sample Jenkins logs")
                .summary("Build Failed due to compilation issue")
                .build();

        return buildService.save(build);
    }

}
