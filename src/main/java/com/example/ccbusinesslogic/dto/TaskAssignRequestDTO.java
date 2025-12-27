package com.example.ccbusinesslogic.dto;

import jakarta.validation.constraints.NotNull;

public class TaskAssignRequestDTO {
    @NotNull
    private Long assigneeId;

    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }
}
