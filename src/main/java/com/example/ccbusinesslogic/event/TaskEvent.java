package com.example.ccbusinesslogic.event;




import com.example.ccbusinesslogic.model.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public class TaskEvent {
    private TaskEventType type;
    private UUID taskId;
    private UUID projectId;
    private TaskStatus status;
    private UUID assigneeId;
    private Instant occurredAt;

    private UUID actorUserId;
    private String actorUsername;

    public TaskEvent() {}

    public TaskEvent(TaskEventType type, UUID taskId, UUID projectId, TaskStatus status,
                     UUID assigneeId, Instant occurredAt, UUID actorUserId, String actorUsername) {
        this.type = type;
        this.taskId = taskId;
        this.projectId = projectId;
        this.status = status;
        this.assigneeId = assigneeId;
        this.occurredAt = occurredAt;
        this.actorUserId = actorUserId;
        this.actorUsername = actorUsername;
    }

    public TaskEventType getType() { return type; }
    public void setType(TaskEventType type) { this.type = type; }

    public UUID getTaskId() { return taskId; }
    public void setTaskId(UUID taskId) { this.taskId = taskId; }

    public UUID getProjectId() { return projectId; }
    public void setProjectId(UUID projectId) { this.projectId = projectId; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public UUID getAssigneeId() { return assigneeId; }
    public void setAssigneeId(UUID assigneeId) { this.assigneeId = assigneeId; }

    public Instant getOccurredAt() { return occurredAt; }
    public void setOccurredAt(Instant occurredAt) { this.occurredAt = occurredAt; }

    @Override
    public String toString() {
        return "TaskEvent{" +
                "type=" + type +
                ", taskId=" + taskId +
                ", projectId=" + projectId +
                ", status=" + status +
                ", assigneeId=" + assigneeId +
                ", occurredAt=" + occurredAt +
                ", actorUserId=" + actorUserId +
                ", actorUsername='" + actorUsername + '\'' +
                '}';
    }

    public UUID getActorUserId() {
        return actorUserId;
    }

    public void setActorUserId(UUID actorUserId) {
        this.actorUserId = actorUserId;
    }

    public String getActorUsername() {
        return actorUsername;
    }

    public void setActorUsername(String actorUsername) {
        this.actorUsername = actorUsername;
    }
}