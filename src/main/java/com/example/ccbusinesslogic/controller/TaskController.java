package com.example.ccbusinesslogic.controller;

import com.example.ccbusinesslogic.dto.*;
import com.example.ccbusinesslogic.model.TaskStatus;
import com.example.ccbusinesslogic.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.List;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponseDTO create(@Valid @RequestBody TaskCreateRequestDTO req) {
        return taskService.create(req);
    }

    @GetMapping
    public List<TaskResponseDTO> listAll() {
        return taskService.listAll();
    }

    @GetMapping("/{id}")
    public TaskResponseDTO get(@PathVariable UUID id) {
        return taskService.getById(id);
    }

    @PutMapping("/update/{id}")
    public TaskResponseDTO updateDetails(@PathVariable UUID id, @Valid @RequestBody TaskUpdateRequestDTO req) {
        return taskService.updateDetails(id, req);
    }

    @PutMapping("/{id}/assign")
    public TaskResponseDTO assign(@PathVariable UUID id, @Valid @RequestBody TaskAssignRequestDTO req) {
        return taskService.assign(id, req);
    }

    @PutMapping("/{id}/unassign")
    public TaskResponseDTO unassign(@PathVariable UUID id) {
        return taskService.unassign(id);
    }

    @PutMapping("/{id}/status")
    public TaskResponseDTO changeStatus(@PathVariable UUID id, @Valid @RequestBody TaskStatusUpdateRequestDTO req) {
        TaskStatus newStatus = req.getStatus();
        return taskService.changeStatus(id, newStatus);
    }
}