package com.example.todo_app.service;

import com.example.todo_app.entity.User;

public interface UserService {
    User register(User user);

    String verify(User user);
}
