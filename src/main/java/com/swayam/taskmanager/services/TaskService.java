package com.swayam.taskmanager.services;

import com.swayam.taskmanager.dto.PageResponse;
import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.entity.Task.Priority;
import com.swayam.taskmanager.entity.Task.Status;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.TaskRepo;
import com.swayam.taskmanager.repository.UserRepo;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TaskService {

    private final TaskRepo taskRepo;
    private final UserRepo userRepo;

    public TaskService(TaskRepo taskRepo, UserRepo userRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResourceNotFoundException("Authenticated user not found");
        }
        String username = authentication.getName();
        User user = userRepo.findByUserName(username);
        if (user == null) {
            user = userRepo.findByEmail(username)
                    .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found in database"));
        }
        return user;
    }

    // CREATE
    public TaskResponseDto createTask(TaskRequestDto dto) {
        User currentUser = getAuthenticatedUser();
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus() != null ? dto.getStatus() : Status.TODO)
                .priority(dto.getPriority() != null ? dto.getPriority() : Priority.MEDIUM)
                .dueDate(dto.getDueDate())
                .user(currentUser)
                .build();

        Task savedTask = taskRepo.save(task);
        return toResponseDTO(savedTask);
    }

    // GET ALL (Pagination + Filtering + Search)
    @Transactional(readOnly = true)
    public PageResponse<TaskResponseDto> getTasks(Status status, Priority priority, String search, Integer userId, Pageable pageable) {
        User currentUser = getAuthenticatedUser();

        // If the user is NOT an ADMIN, enforce that they can ONLY see their own tasks
        final Integer effectiveUserId = (currentUser.getRole() == User.Role.ADMIN && userId != null)
                ? userId
                : currentUser.getId();

        Specification<Task> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("user").get("id"), effectiveUserId));

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (priority != null) {
                predicates.add(cb.equal(root.get("priority"), priority));
            }

            if (search != null && !search.trim().isEmpty()) {
                String searchPattern = "%" + search.trim().toLowerCase() + "%";
                Predicate titleLike = cb.like(cb.lower(root.get("title")), searchPattern);
                Predicate descLike = cb.like(cb.lower(root.get("description")), searchPattern);
                predicates.add(cb.or(titleLike, descLike));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<Task> tasks = taskRepo.findAll(spec, pageable);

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
    @Transactional(readOnly = true)
    public TaskResponseDto getTask(Integer id) {
        User currentUser = getAuthenticatedUser();
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        // Ownership Check: Current User must be owner OR an ADMIN
        if (currentUser.getRole() != User.Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }

        return toResponseDTO(task);
    }

    // UPDATE
    public TaskResponseDto editTask(Integer id, TaskRequestDto dto) {
        User currentUser = getAuthenticatedUser();
        Task existingTask = taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        // Ownership Check: Current User must be owner OR an ADMIN
        if (currentUser.getRole() != User.Role.ADMIN && !existingTask.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }

        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            existingTask.setStatus(dto.getStatus());
        }
        if (dto.getPriority() != null) {
            existingTask.setPriority(dto.getPriority());
        }
        if (dto.getDueDate() != null) {
            existingTask.setDueDate(dto.getDueDate());
        }
        existingTask.setUpdatedAt(LocalDateTime.now());

        Task updatedTask = taskRepo.save(existingTask);
        return toResponseDTO(updatedTask);
    }

    // DELETE (Soft delete via @SQLDelete)
    public void deleteTask(Integer id) {
        User currentUser = getAuthenticatedUser();
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        // Ownership Check: Current User must be owner OR an ADMIN
        if (currentUser.getRole() != User.Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }

        taskRepo.delete(task);
    }

    // DASHBOARD STATS
    @Transactional(readOnly = true)
    public Map<String, Object> getTaskStats() {
        User currentUser = getAuthenticatedUser();
        List<Task> allUserTasks = taskRepo.findAllByUserId(currentUser.getId());

        long total = allUserTasks.size();
        long todo = allUserTasks.stream().filter(t -> t.getStatus() == Status.TODO || t.getStatus() == Status.PENDING).count();
        long inProgress = allUserTasks.stream().filter(t -> t.getStatus() == Status.IN_PROGRESS).count();
        long completed = allUserTasks.stream().filter(t -> t.getStatus() == Status.COMPLETED).count();
        long highPriority = allUserTasks.stream().filter(t -> t.getPriority() == Priority.HIGH).count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("todo", todo);
        stats.put("inProgress", inProgress);
        stats.put("completed", completed);
        stats.put("highPriority", highPriority);

        return stats;
    }

    // MAPPING
    private TaskResponseDto toResponseDTO(Task task) {
        return TaskResponseDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .userId(task.getUser() != null ? task.getUser().getId() : null)
                .userName(task.getUser() != null ? task.getUser().getUserName() : null)
                .build();
    }
}