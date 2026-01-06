package com.example.todo_app.service.impl;

import com.example.todo_app.entity.Task;
import com.example.todo_app.repo.TaskRepo;
import com.example.todo_app.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class TaskServiceImpl implements TaskService {
    private TaskRepo taskRepo;

    @Autowired
    public TaskServiceImpl(TaskRepo taskRepo){
        this.taskRepo = taskRepo;
    }
    @Override
    public List<Task> getAll() {
        return taskRepo.findAll();
    }

    @Override
    @Transactional
    public Task add(Task task) {
        return taskRepo.save(task);
    }

    @Override
    @Transactional
    public Long remove(Long id) {
        taskRepo.deleteById(id);
        return id;
    }

    @Override
    public Task update(Long id) {
        Task dbTask = taskRepo.findById(id).orElseThrow(() -> new RuntimeException());
        dbTask.setIsActive(!dbTask.getIsActive());
        return taskRepo.save(dbTask);
    }


}
