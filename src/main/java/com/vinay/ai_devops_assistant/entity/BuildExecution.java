package com.vinay.ai_devops_assistant.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "build_execution")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String jobName;

    private Integer buildNumber;

    private String status;

    @Lob
    private String logs;

    @Lob
    private String summary;
}
