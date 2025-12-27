package com.example.ccbusinesslogic.event;

import com.example.ccbusinesslogic.model.Task;
import lombok.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TaskEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public TaskEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate,
            @org.springframework.beans.factory.annotation.Value("${app.kafka.topic}")
            String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(TaskEventType type, Task task) {
        TaskEvent event = new TaskEvent(
                type,
                task.getId(),
                task.getProjectId(),
                task.getStatus(),
                task.getAssigneeId(),
                Instant.now()
        );

        kafkaTemplate.send(topic, String.valueOf(task.getId()), event);
    }
}