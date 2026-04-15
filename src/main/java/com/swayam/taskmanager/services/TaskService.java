package com.swayam.taskmanager.services;

import com.swayam.taskmanager.dto.PageResponse;
import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.entity.Task.Status;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.TaskRepo;
import com.swayam.taskmanager.repository.UserRepo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;

@Service
public class TaskService {

    private final TaskRepo tskRepo;
    private final UserRepo userRepo;

    public TaskService(TaskRepo tskRepo, UserRepo userRepo){
        this.tskRepo = tskRepo;
        this.userRepo = userRepo;
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepo.findByUserName(username);
        if (user == null) {
            throw new ResourceNotFoundException("Authenticated user not found in database");
        }
        return user;
    }

    // CREATE
    public TaskResponseDto createTask(TaskRequestDto dto) {
        User currentUser = getAuthenticatedUser();
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .user(currentUser)
                .status(Status.PENDING)
                .build();
        
        Task savedTask = tskRepo.save(task);
        return toResponseDTO(savedTask);
    }

    // GET ALL (Pagination + Filtering)
    public PageResponse<TaskResponseDto> getTasks(Status status, Integer userId, Pageable pageable) {
        User currentUser = getAuthenticatedUser();
        Page<Task> tasks;

        // If the user is NOT an ADMIN, they can ONLY see their own tasks
        if (currentUser.getRole() != User.Role.ADMIN) {
            userId = currentUser.getId();
        }

        if (status != null && userId != null) {
            tasks = tskRepo.findByStatusAndUserId(status, userId, pageable);
        } else if (status != null) {
            tasks = tskRepo.findByStatus(status, pageable);
        } else if (userId != null) {
            tasks = tskRepo.findByUserId(userId, pageable);
        } else {
            tasks = tskRepo.findAll(pageable);
        }

        return new PageResponse<>(
                tasks.getContent().stream().map(this::toResponseDTO).toList(),
                tasks.getNumber(),
                tasks.getSize(),
                tasks.getTotalElements(),
                tasks.getTotalPages(),
                tasks.isLast()
        );
    }

    // GET BY ID
    public TaskResponseDto getTask(Integer id) {
        User currentUser = getAuthenticatedUser();
        Task task = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        // Ownership Check
        if (currentUser.getRole() != User.Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Task not found");
        }

        return toResponseDTO(task);
    }

    // UPDATE
    public TaskResponseDto editTask(Integer id, TaskRequestDto dto) {
        User currentUser = getAuthenticatedUser();
        Task existingTask = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        // Ownership Check: Current User must be owner OR an ADMIN
        if (currentUser.getRole() != User.Role.ADMIN && !existingTask.getUser().getId().equals(currentUser.getId())) {
             throw new ResourceNotFoundException("Task not found"); // Hidden for security (pretend it doesn't exist)
        }

        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        // Note: We no longer allow changing the owner (user) via DTO for security reasons

        Task updatedTask = tskRepo.save(existingTask);
        return toResponseDTO(updatedTask);
    }

    // DELETE
    public void deleteTask(Integer id) {
        User currentUser = getAuthenticatedUser();
        Task task = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        // Ownership Check
        if (currentUser.getRole() != User.Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Task not found");
        }

        tskRepo.delete(task);
    }

    // MAPPING

    private TaskResponseDto toResponseDTO(Task task) {

        return TaskResponseDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus().name())
                .createdAt(task.getCreatedAt())
                .userId(task.getUser().getId())
                .build();
    }
}