package com.taskmanager.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
 
import org.springframework.stereotype.Service;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskRequest;
import com.taskmanager.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Get all tasks, with optional filter
    public List<Task> getAllTasks(String filter) {
        List<Task> tasks = taskRepository.findAll();

        if ("completed".equalsIgnoreCase(filter)) {
            return tasks.stream().filter(Task::isCompleted).collect(Collectors.toList());
        } else if ("incomplete".equalsIgnoreCase(filter)) {
            return tasks.stream().filter(t -> !t.isCompleted()).collect(Collectors.toList());
        }

        return tasks;
    }

    // Create a new task
    public Task createTask(String title) {
        Task task = new Task(title.trim());
        return taskRepository.save(task);
    }

    // Update a task (title and/or completed status)
    public Optional<Task> updateTask(Long id, TaskRequest request) {
        return taskRepository.findById(id).map(task -> {
            if (request.getCompleted() != null) {
                task.setCompleted(request.getCompleted());
            }
            if (request.getTitle() != null && !request.getTitle().isBlank()) {
                task.setTitle(request.getTitle().trim());
            }
            return taskRepository.save(task);
        });
    }

    // Delete a task
    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
