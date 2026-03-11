package com.todoapp.dto;

import com.todoapp.entity.TaskStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskResponseDTO {

    private Long id;
    private String titre;
    private String description;
    private TaskStatus status;
}
