package com.taskmanager.repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.taskmanager.model.Task;

@Repository
public class TaskRepository {

    private final Map<Long, Task> store = new ConcurrentHashMap<>();

    public TaskRepository() {
        // The Task constructor now generates Long IDs automatically
        Task t1 = new Task("Review assignment requirements");
        t1.setCompleted(true);
        store.put(t1.getId(), t1);

        Task t2 = new Task("Build the Spring Boot backend");
        store.put(t2.getId(), t2);

        Task t3 = new Task("Build the frontend UI");
        store.put(t3.getId(), t3);
    }

    public List<Task> findAll() {
        List<Task> list = new ArrayList<>(store.values());
        list.sort(Comparator.comparing(Task::getCreatedAt).reversed());
        return list;
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public Task save(Task task) {
        store.put(task.getId(), task);
        return task;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}

