package com.example.ccbusinesslogic.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class TaskAssignRequestDTO {
    @NotNull
    private UUID assigneeId;

    public UUID getAssigneeId() { return assigneeId; }
    public void setAssigneeId(UUID assigneeId) { this.assigneeId = assigneeId; }
}
