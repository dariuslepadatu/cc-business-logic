package com.example.ccbusinesslogic.event;

import com.example.ccbusinesslogic.model.TaskStatus;

import java.time.Instant;

public class TaskEvent {
    private TaskEventType type;
    private Long taskId;
    private Long projectId;
    private TaskStatus status;
    private Long assigneeId;
    private Instant occurredAt;

    public TaskEvent() {}

    public TaskEvent(TaskEventType type, Long taskId, Long projectId, TaskStatus status, Long assigneeId, Instant occurredAt) {
        this.type = type;
        this.taskId = taskId;
        this.projectId = projectId;
        this.status = status;
        this.assigneeId = assigneeId;
        this.occurredAt = occurredAt;
    }

    // getters/setters
    public TaskEventType getType() { return type; }
    public void setType(TaskEventType type) { this.type = type; }

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

    public Instant getOccurredAt() { return occurredAt; }
    public void setOccurredAt(Instant occurredAt) { this.occurredAt = occurredAt; }
}
