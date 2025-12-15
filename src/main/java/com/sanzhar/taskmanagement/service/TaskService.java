package com.sanzhar.taskmanagement.service;

import com.sanzhar.taskmanagement.dto.TaskRequest;
import com.sanzhar.taskmanagement.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse create(TaskRequest request);

    List<TaskResponse> getAll();

    TaskResponse getById(Long id);

    TaskResponse update(Long id, TaskRequest request);

    void delete(Long id);
}
