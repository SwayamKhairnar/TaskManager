package com.swayam.taskmanager.controller;


import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody User user){
        try {
            return ResponseEntity.ok(userService.createUser(user));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<User>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?extends Object>getUser(@PathVariable Integer id){
        try {
            return ResponseEntity.ok(userService.getUser(id));
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
