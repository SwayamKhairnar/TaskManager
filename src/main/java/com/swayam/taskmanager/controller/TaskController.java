package com.swayam.taskmanager.controller;

import com.swayam.taskmanager.dto.PageResponse;
import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task.Priority;
import com.swayam.taskmanager.entity.Task.Status;
import com.swayam.taskmanager.services.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tasks")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Tasks", description = "Endpoints for managing user tasks with CRUD, filtering, search, and pagination")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(summary = "Get all tasks", description = "Retrieves tasks for the authenticated user with optional status/priority filtering, keyword search, pagination, and sorting")
    public ResponseEntity<PageResponse<TaskResponseDto>> getTasks(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer userId,
            @PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(taskService.getTasks(status, priority, search, userId, pageable));
    }

    @GetMapping("/stats")
    @Operation(summary = "Get task statistics", description = "Returns task counts by status and priority for the dashboard")
    public ResponseEntity<Map<String, Object>> getTaskStats() {
        return ResponseEntity.ok(taskService.getTaskStats());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID", description = "Retrieves a single task by ID for the authenticated owner")
    public ResponseEntity<TaskResponseDto> getTask(@PathVariable Integer id) {
        return ResponseEntity.ok(taskService.getTask(id));
    }

    @PostMapping
    @Operation(summary = "Create task", description = "Creates a new task assigned to the authenticated user")
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update task", description = "Updates an existing task owned by the authenticated user")
    public ResponseEntity<TaskResponseDto> editTask(
            @PathVariable Integer id,
            @Valid @RequestBody TaskRequestDto dto) {
        return ResponseEntity.ok(taskService.editTask(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete task", description = "Soft-deletes a task owned by the authenticated user")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}