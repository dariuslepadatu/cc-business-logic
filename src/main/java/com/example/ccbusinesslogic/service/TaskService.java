package com.example.ccbusinesslogic.service;

import com.example.ccbusinesslogic.dto.TaskAssignRequestDTO;
import com.example.ccbusinesslogic.dto.TaskCreateRequestDTO;
import com.example.ccbusinesslogic.dto.TaskResponseDTO;
import com.example.ccbusinesslogic.dto.TaskUpdateRequestDTO;
import com.example.ccbusinesslogic.exceptions.BadRequestException;
import com.example.ccbusinesslogic.model.TaskStatus;

public interface TaskService {
    TaskResponseDTO create(TaskCreateRequestDTO req);
    TaskResponseDTO updateDetails(Long taskId, TaskUpdateRequestDTO req);
    TaskResponseDTO assign(Long taskId, TaskAssignRequestDTO req);
    TaskResponseDTO unassign(Long taskId);
    TaskResponseDTO changeStatus(Long taskId, TaskStatus newStatus) throws BadRequestException;
    TaskResponseDTO getById(Long taskId);
}
