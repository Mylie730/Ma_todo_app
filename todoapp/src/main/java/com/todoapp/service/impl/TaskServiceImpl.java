package com.todoapp.service.impl;

import com.todoapp.dto.TaskRequestDTO;
import com.todoapp.dto.TaskResponseDTO;
import com.todoapp.entity.Task;
import com.todoapp.entity.TaskStatus;
import com.todoapp.exception.ResourceNotFoundException;
import com.todoapp.mapper.TaskMapper;
import com.todoapp.repository.TaskRepository;
import com.todoapp.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        Task task = TaskMapper.toEntity(dto);
        Task saved = repository.save(task);
        return TaskMapper.toDTO(saved);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche introuvable"));

        task.setTitre(dto.getTitre());
        task.setDescription(dto.getDescription());

        return TaskMapper.toDTO(repository.save(task));
    }

    @Override
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        return repository.findAll()
                .stream()
                .map(TaskMapper::toDTO)
                .toList();
    }

    @Override
    public TaskResponseDTO markAsCompleted(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tâche avec id " + id + " non trouvé"));

        task.setStatus(TaskStatus.TERMINE);
        return TaskMapper.toDTO(repository.save(task));
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tâche avec id " + id + " non trouvé"));
        return TaskMapper.toDTO(task);
    }
}
