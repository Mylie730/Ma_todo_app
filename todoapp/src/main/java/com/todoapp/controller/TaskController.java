package com.todoapp.controller;

import com.todoapp.dto.TaskRequestDTO;
import com.todoapp.dto.TaskResponseDTO;
import com.todoapp.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    // ✅ LIST ALL TASKS
    @GetMapping
    public String getAll(Model model) {

        List<TaskResponseDTO> tasks = service.getAllTasks();

        model.addAttribute("tasks", tasks);

        return "task-list";
    }

    // ✅ FORM TO CREATE TASK
    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("task", new TaskRequestDTO());

        return "task-form";
    }

    // ✅ CREATE TASK
    @PostMapping
    public String create(@Valid TaskRequestDTO dto) {

        service.createTask(dto);

        return "redirect:/tasks";
    }

    // ✅ DELETE TASK
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        service.deleteTask(id);

        return "redirect:/tasks";
    }

    // ✅ MARK AS COMPLETED
    @GetMapping("/complete/{id}")
    public String complete(@PathVariable Long id) {

        service.markAsCompleted(id);

        return "redirect:/tasks";
    }

    // ✅ FORM TO EDIT TASK
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        TaskResponseDTO task = service.getTaskById(id);
        model.addAttribute("task", task);
        model.addAttribute("isEdit", true);

        return "task-form";
    }

    // ✅ UPDATE TASK
    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @Valid TaskRequestDTO dto) {

        service.updateTask(id, dto);

        return "redirect:/tasks";
    }

}

