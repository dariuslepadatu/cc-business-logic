package com.example.ccbusinesslogic.service;

import com.example.ccbusinesslogic.dto.TaskAssignRequestDTO;
import com.example.ccbusinesslogic.dto.TaskCreateRequestDTO;
import com.example.ccbusinesslogic.dto.TaskResponseDTO;
import com.example.ccbusinesslogic.dto.TaskUpdateRequestDTO;
import com.example.ccbusinesslogic.event.TaskEventProducer;
import com.example.ccbusinesslogic.event.TaskEventType;
import com.example.ccbusinesslogic.exceptions.BadRequestException;
import com.example.ccbusinesslogic.exceptions.NotFoundException;
import com.example.ccbusinesslogic.identity.UserContext;
import com.example.ccbusinesslogic.model.Task;
import com.example.ccbusinesslogic.model.TaskStatus;
import com.example.ccbusinesslogic.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.List;


@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskEventProducer eventProducer;

    public TaskServiceImpl(TaskRepository taskRepository, TaskEventProducer eventProducer) {
        this.taskRepository = taskRepository;
        this.eventProducer = eventProducer;
    }

    @Override
    @Transactional
    public TaskResponseDTO create(TaskCreateRequestDTO req) {
        Task t = new Task();
        t.setProjectId(req.getProjectId());
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setDifficulty(req.getDifficulty());
        t.setUrgency(req.getUrgency());
        t.setStatus(TaskStatus.NEASIGNAT);
        t.setAssigneeId(null);

        t.setCreatedByUserId(UserContext.userId());
        t.setCreatedByUsername(UserContext.username());

        t.setLastModifiedByUserId(UserContext.userId());
        t.setLastModifiedByUsername(UserContext.username());

        Task saved = taskRepository.save(t);
        eventProducer.publish(TaskEventType.TASK_CREATED, saved);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public TaskResponseDTO updateDetails(UUID taskId, TaskUpdateRequestDTO req) {
        Task t = find(taskId);
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setDifficulty(req.getDifficulty());
        t.setUrgency(req.getUrgency());

        t.setLastModifiedByUserId(UserContext.userId());
        t.setLastModifiedByUsername(UserContext.username());

        Task saved = taskRepository.save(t);
        eventProducer.publish(TaskEventType.TASK_UPDATED, saved);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public TaskResponseDTO assign(UUID taskId, TaskAssignRequestDTO req) {
        Task t = find(taskId);
        t.setAssigneeId(req.getAssigneeId());

        // dacă e neasignat și vrei să îl treci automat în IN_PROGRES, poți:
        // t.setStatus(TaskStatus.IN_PROGRES);

        t.setLastModifiedByUserId(UserContext.userId());
        t.setLastModifiedByUsername(UserContext.username());
        t.setStatus(TaskStatus.IN_PROGRES);


        Task saved = taskRepository.save(t);
        eventProducer.publish(TaskEventType.TASK_ASSIGNED, saved);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public TaskResponseDTO unassign(UUID taskId) {
        Task t = find(taskId);
        t.setAssigneeId(null);
        t.setStatus(TaskStatus.NEASIGNAT);

        t.setLastModifiedByUserId(UserContext.userId());
        t.setLastModifiedByUsername(UserContext.username());


        Task saved = taskRepository.save(t);
        eventProducer.publish(TaskEventType.TASK_UNASSIGNED, saved);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public TaskResponseDTO changeStatus(UUID taskId, TaskStatus newStatus)  throws BadRequestException {
        Task t = find(taskId);

        // reguli simple
        if (newStatus == TaskStatus.IN_PROGRES && t.getAssigneeId() == null) {
            throw new BadRequestException("Nu poti trece in IN_PROGRES un task neasignat.");
        }

        validateTransition(t.getStatus(), newStatus);

        t.setLastModifiedByUserId(UserContext.userId());
        t.setLastModifiedByUsername(UserContext.username());


        t.setStatus(newStatus);

        Task saved = taskRepository.save(t);
        eventProducer.publish(TaskEventType.TASK_STATUS_CHANGED, saved);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> listAll() {
        return taskRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponseDTO getById(UUID taskId) {
        return toResponse(find(taskId));
    }

    private Task find(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task inexistent: " + id));
    }

    private void validateTransition(TaskStatus from, TaskStatus to) throws BadRequestException {
        // super simplu: permite orice în afară de "TERMINAT -> altceva"
        if (from == TaskStatus.TERMINAT && to != TaskStatus.TERMINAT) {
            throw new BadRequestException("Un task TERMINAT nu poate reveni la alt status.");
        }
    }

    private TaskResponseDTO toResponse(Task t) {
        TaskResponseDTO r = new TaskResponseDTO();
        r.setId(t.getId());
        r.setProjectId(t.getProjectId());
        r.setTitle(t.getTitle());
        r.setDescription(t.getDescription());
        r.setDifficulty(t.getDifficulty());
        r.setUrgency(t.getUrgency());
        r.setStatus(t.getStatus());
        r.setAssigneeId(t.getAssigneeId());
        r.setCreatedAt(t.getCreatedAt());
        r.setUpdatedAt(t.getUpdatedAt());

        r.setCreatedByUserId(t.getCreatedByUserId());
        r.setCreatedByUsername(t.getCreatedByUsername());
        r.setLastModifiedByUserId(t.getLastModifiedByUserId());
        r.setLastModifiedByUsername(t.getLastModifiedByUsername());

        return r;
    }

}
