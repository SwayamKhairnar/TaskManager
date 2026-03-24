package com.swayam.taskmanager.services;

import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.TaskRepo;
import com.swayam.taskmanager.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepo tskRepo;
    private final UserRepo userRepo;

    public TaskService(TaskRepo tskRepo, UserRepo userRepo){
        this.tskRepo = tskRepo;
        this.userRepo = userRepo;
    }

    // CREATE
    public TaskResponseDto createTask(TaskRequestDto dto) {

        Task task = toEntity(dto);
        Task savedTask = tskRepo.save(task);

        return toResponseDTO(savedTask);
    }

    //  GET ALL
    public List<TaskResponseDto> getTasks() {
        return tskRepo.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    //  GET BY ID
    public TaskResponseDto getTask(Integer id) {
        Task task = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        return toResponseDTO(task);
    }

    //  UPDATE
    public TaskResponseDto editTask(Integer id, TaskRequestDto dto) {

        Task existingTask = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // update fields safely
        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        existingTask.setUser(user);

        Task updatedTask = tskRepo.save(existingTask);

        return toResponseDTO(updatedTask);
    }

    public void deleteTask(Integer id) {

        Task task = tskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        tskRepo.delete(task);
    }

    // MAPPING
    private Task toEntity(TaskRequestDto dto) {

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .user(user)
                .status(Task.Status.PENDING)
                .build();
    }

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