package com.vinay.ai_devops_assistant.repository;

import com.vinay.ai_devops_assistant.entity.BuildExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BuildExecutionRepository extends JpaRepository<BuildExecution, Long> {

}
