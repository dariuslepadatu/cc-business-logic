package com.example.ccbusinesslogic.controller;

import com.example.ccbusinesslogic.dto.*;
import com.example.ccbusinesslogic.model.TaskStatus;
import com.example.ccbusinesslogic.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/{id}")
    public TaskResponseDTO get(@PathVariable Long id) {
        return taskService.getById(id);
    }

    @PutMapping("/{id}")
    public TaskResponseDTO updateDetails(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequestDTO req) {
        return taskService.updateDetails(id, req);
    }

    @PutMapping("/{id}/assign")
    public TaskResponseDTO assign(@PathVariable Long id, @Valid @RequestBody TaskAssignRequestDTO req) {
        return taskService.assign(id, req);
    }

    @PutMapping("/{id}/unassign")
    public TaskResponseDTO unassign(@PathVariable Long id) {
        return taskService.unassign(id);
    }

    @PutMapping("/{id}/status")
    public TaskResponseDTO changeStatus(@PathVariable Long id, @Valid @RequestBody TaskStatusUpdateRequestDTO req) {
        TaskStatus newStatus = req.getStatus();
        return taskService.changeStatus(id, newStatus);
    }
}