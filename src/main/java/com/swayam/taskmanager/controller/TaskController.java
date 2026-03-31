package com.swayam.taskmanager.controller;

import com.swayam.taskmanager.dto.PageResponse;
import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.services.TaskService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<TaskResponseDto>> getTasks(
            @RequestParam(required = false) Task.Status status,
            @RequestParam(required = false) Integer userId,
            Pageable pageable) {

        return ResponseEntity.ok(taskService.getTasks(status, userId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTask(@PathVariable Integer id){
        return ResponseEntity.ok(taskService.getTask(id));
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(
            @Valid @RequestBody TaskRequestDto dto){
        return ResponseEntity.ok(taskService.createTask(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> editTask(
            @PathVariable Integer id,
            @Valid @RequestBody TaskRequestDto dto){
        return ResponseEntity.ok(taskService.editTask(id, dto));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteTask(
            @PathVariable Integer id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}