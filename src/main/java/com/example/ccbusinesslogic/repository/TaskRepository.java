package com.example.ccbusinesslogic.repository;

import com.example.ccbusinesslogic.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
