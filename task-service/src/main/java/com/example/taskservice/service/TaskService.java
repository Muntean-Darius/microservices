package com.example.taskservice.service;

import com.example.taskservice.client.UserServiceClient;
import com.example.taskservice.dto.TaskCreateRequest;
import com.example.taskservice.dto.TaskResponse;
import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserServiceClient userServiceClient;

    public TaskResponse createTask(TaskCreateRequest request) {
        userServiceClient.ensureUserExists(request.userId());
        Task task = Task.builder()
                .title(request.title())
                .description(request.description())
                .userId(request.userId())
                .build();
        Task saved = taskRepository.save(task);
        return toResponse(saved);
    }

    public List<TaskResponse> getTasksByUserId(Long userId) {
        userServiceClient.ensureUserExists(userId);
        return taskRepository.findByUserId(userId)
                .stream()
                .map(TaskService::toResponse)
                .toList();
    }

    private static TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.getUserId());
    }
}
