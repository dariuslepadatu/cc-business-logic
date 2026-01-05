package com.example.ccbusinesslogic.dto;

import com.example.ccbusinesslogic.model.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public class TaskResponseDTO {
    private UUID id;
    private UUID projectId;
    private String title;
    private String description;
    private int difficulty;
    private int urgency;
    private TaskStatus status;
    private UUID assigneeId;
    private Instant createdAt;
    private Instant updatedAt;

    private UUID createdByUserId;
    private String createdByUsername;

    private UUID lastModifiedByUserId;
    private String lastModifiedByUsername;


    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getProjectId() { return projectId; }
    public void setProjectId(UUID projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDifficulty() { return difficulty; }
    public void setDifficulty(int difficulty) { this.difficulty = difficulty; }

    public int getUrgency() { return urgency; }
    public void setUrgency(int urgency) { this.urgency = urgency; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public UUID getAssigneeId() { return assigneeId; }
    public void setAssigneeId(UUID assigneeId) { this.assigneeId = assigneeId; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public UUID getCreatedByUserId() { return createdByUserId; }
    public void setCreatedByUserId(UUID createdByUserId) { this.createdByUserId = createdByUserId; }

    public String getCreatedByUsername() { return createdByUsername; }
    public void setCreatedByUsername(String createdByUsername) { this.createdByUsername = createdByUsername; }

    public UUID getLastModifiedByUserId() { return lastModifiedByUserId; }
    public void setLastModifiedByUserId(UUID lastModifiedByUserId) { this.lastModifiedByUserId = lastModifiedByUserId; }

    public String getLastModifiedByUsername() { return lastModifiedByUsername; }
    public void setLastModifiedByUsername(String lastModifiedByUsername) { this.lastModifiedByUsername = lastModifiedByUsername; }
}
