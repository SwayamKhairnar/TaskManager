package com.swayam.taskmanager.controller;

import com.swayam.taskmanager.dto.UserRequestDto;
import com.swayam.taskmanager.dto.UserResponseDto;
import com.swayam.taskmanager.services.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

//    @PostMapping
//    public ResponseEntity<UserResponseDto> createUser(
//            @Valid @RequestBody UserRequestDto dto) {
//
//        return ResponseEntity.ok(userService.createUser(dto));
//    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Integer id){
        return ResponseEntity.ok(userService.getUser(id));
    }
}