package com.example.controller;

import com.example.model.User;
import com.example.repository.UserBatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserBatchController {
    private final UserBatchRepository repository;

    @PostMapping("/batch")
    public String insertBatch() {
        List<User> users = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            users.add(new User("User " + i, 18));
        }

        int inserted = repository.insertBatch(users);
        return "Inserted rows: " + inserted;
    }
}
