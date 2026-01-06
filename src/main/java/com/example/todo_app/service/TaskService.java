package com.example.todo_app.service;

import com.example.todo_app.entity.Task;

import java.util.List;

public interface TaskService {

    List<Task> getAll();
    Task add(Task task);
    Long remove(Long id);
    Task update(Long id);
}
