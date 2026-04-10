package com.taskmanager.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public class Task {

    // Helper to generate unique numeric IDs
    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private Long id; // Changed from String to Long
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;

    // Constructor
    public Task(String title) {
        this.id = ID_GENERATOR.getAndIncrement(); // Generates 1, 2, 3...
        this.title = title;
        this.completed = false;
        this.createdAt = LocalDateTime.now();
    }

    // Default constructor (needed for JSON)
    public Task() {
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public Long getId() { return id; } // Changed return type to Long
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; } // Changed parameter to Long
    public void setTitle(String title) { this.title = title; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
