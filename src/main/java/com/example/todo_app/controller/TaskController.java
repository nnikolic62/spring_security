package com.example.todo_app.controller;

import com.example.todo_app.entity.Task;
import com.example.todo_app.security.JWTService;
import com.example.todo_app.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private final TaskService taskService;
    private final JWTService jwtService;

    @Autowired
    public TaskController(TaskService taskService, JWTService jwtService) {
        this.taskService = taskService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAll(){
        String token = jwtService.generateToken("nemanja");
        System.out.println(token);
        return ResponseEntity.ok(taskService.getAll());
    }

    @PostMapping
    public ResponseEntity<Task> add(@RequestBody Task task){
        return new ResponseEntity<>(taskService.add(task), HttpStatus.CREATED);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Long> remove(@PathVariable Long taskId){
        return ResponseEntity.ok(taskService.remove(taskId));
    }

    @PatchMapping("/{taskId}")
    public ResponseEntity<Task> update(@PathVariable Long taskId){
        return  ResponseEntity.ok(taskService.update(taskId));
    }
}
