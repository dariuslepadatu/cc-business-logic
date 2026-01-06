package com.example.ccbusinesslogic.service;

import com.example.ccbusinesslogic.dto.TaskAssignRequestDTO;
import com.example.ccbusinesslogic.dto.TaskCreateRequestDTO;
import com.example.ccbusinesslogic.dto.TaskResponseDTO;
import com.example.ccbusinesslogic.dto.TaskUpdateRequestDTO;
import com.example.ccbusinesslogic.exceptions.BadRequestException;
import com.example.ccbusinesslogic.model.TaskStatus;

import java.util.UUID;
import java.util.List;

public interface TaskService {
    TaskResponseDTO create(TaskCreateRequestDTO req);
    TaskResponseDTO updateDetails(UUID taskId, TaskUpdateRequestDTO req);
    TaskResponseDTO assign(UUID taskId, TaskAssignRequestDTO req);
    TaskResponseDTO unassign(UUID taskId);
    TaskResponseDTO changeStatus(UUID taskId, TaskStatus newStatus) throws BadRequestException;
    TaskResponseDTO getById(UUID taskId);
    List<TaskResponseDTO> listAll();
}
