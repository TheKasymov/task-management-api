package com.sanzhar.taskmanagement.repository;

import com.sanzhar.taskmanagement.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
