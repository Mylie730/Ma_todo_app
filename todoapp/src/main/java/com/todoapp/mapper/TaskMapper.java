package com.todoapp.mapper;

import com.todoapp.dto.TaskRequestDTO;
import com.todoapp.dto.TaskResponseDTO;
import com.todoapp.entity.Task;
import com.todoapp.entity.TaskStatus;

public class TaskMapper {

    public static Task toEntity(TaskRequestDTO dto) {
        return Task.builder()
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .status(TaskStatus.EN_COURS)
                .build();
    }

    public static TaskResponseDTO toDTO(Task task) {
        return TaskResponseDTO.builder()
                .id(task.getId())
                .titre(task.getTitre())
                .description(task.getDescription())
                .status(task.getStatus())
                .build();
    }
}
