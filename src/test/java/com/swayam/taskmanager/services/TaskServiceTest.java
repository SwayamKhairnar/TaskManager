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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepo taskRepo;

    @Mock
    private UserRepo userRepo;

    @InjectMocks
    private TaskService taskService;

    private User testUser;
    private User otherUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1)
                .userName("testuser")
                .email("test@example.com")
                .role(User.Role.USER)
                .build();

        otherUser = User.builder()
                .id(2)
                .userName("otheruser")
                .email("other@example.com")
                .role(User.Role.USER)
                .build();

        // Use standard UsernamePasswordAuthenticationToken
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("testuser", null, Collections.emptyList())
        );

        lenient().when(userRepo.findByUserName("testuser")).thenReturn(testUser);
    }

    @Test
    void createTask_ShouldAssignToAuthenticatedUser() {
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle("Test Task");
        dto.setDescription("Test Description");
        dto.setPriority(Priority.HIGH);
        dto.setDueDate(LocalDate.now().plusDays(5));

        when(taskRepo.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            task.setId(10);
            return task;
        });

        TaskResponseDto response = taskService.createTask(dto);

        assertNotNull(response);
        assertEquals("Test Task", response.getTitle());
        assertEquals(Priority.HIGH, response.getPriority());
        assertEquals(Status.TODO, response.getStatus());
        assertEquals(1, response.getUserId());
        verify(taskRepo).save(any(Task.class));
    }

    @Test
    void getTask_ShouldReturnTask_WhenUserIsOwner() {
        Task task = Task.builder()
                .id(1)
                .title("My Task")
                .user(testUser)
                .status(Status.TODO)
                .build();

        when(taskRepo.findById(1)).thenReturn(Optional.of(task));

        TaskResponseDto response = taskService.getTask(1);

        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals("My Task", response.getTitle());
    }

    @Test
    void getTask_ShouldThrowException_WhenUserIsNotOwner() {
        Task task = Task.builder()
                .id(2)
                .title("Other Task")
                .user(otherUser)
                .build();

        when(taskRepo.findById(2)).thenReturn(Optional.of(task));

        assertThrows(ResourceNotFoundException.class, () -> taskService.getTask(2));
    }

    @Test
    void editTask_ShouldUpdateTask_WhenUserIsOwner() {
        Task existingTask = Task.builder()
                .id(1)
                .title("Old Title")
                .description("Old Desc")
                .status(Status.TODO)
                .priority(Priority.LOW)
                .user(testUser)
                .build();

        when(taskRepo.findById(1)).thenReturn(Optional.of(existingTask));
        when(taskRepo.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskRequestDto updateDto = new TaskRequestDto();
        updateDto.setTitle("Updated Title");
        updateDto.setDescription("Updated Desc");
        updateDto.setStatus(Status.COMPLETED);
        updateDto.setPriority(Priority.HIGH);

        TaskResponseDto response = taskService.editTask(1, updateDto);

        assertNotNull(response);
        assertEquals("Updated Title", response.getTitle());
        assertEquals(Status.COMPLETED, response.getStatus());
        assertEquals(Priority.HIGH, response.getPriority());
    }

    @Test
    void deleteTask_ShouldThrowException_WhenUserIsNotOwner() {
        Task taskOwnedByOther = Task.builder()
                .id(100)
                .title("Hidden Task")
                .user(otherUser)
                .build();

        when(taskRepo.findById(100)).thenReturn(Optional.of(taskOwnedByOther));

        assertThrows(ResourceNotFoundException.class, () -> taskService.deleteTask(100));

        verify(taskRepo, never()).delete(any(Task.class));
    }

    @Test
    void deleteTask_ShouldSucceed_WhenUserIsOwner() {
        Task taskOwnedByMe = Task.builder()
                .id(1)
                .title("My Task")
                .user(testUser)
                .build();

        when(taskRepo.findById(1)).thenReturn(Optional.of(taskOwnedByMe));

        taskService.deleteTask(1);

        verify(taskRepo).delete(taskOwnedByMe);
    }

    @Test
    void getTaskStats_ShouldReturnCorrectCounts() {
        List<Task> tasks = List.of(
                Task.builder().id(1).title("T1").status(Status.TODO).priority(Priority.HIGH).user(testUser).build(),
                Task.builder().id(2).title("T2").status(Status.IN_PROGRESS).priority(Priority.MEDIUM).user(testUser).build(),
                Task.builder().id(3).title("T3").status(Status.COMPLETED).priority(Priority.LOW).user(testUser).build()
        );

        when(taskRepo.findAllByUserId(1)).thenReturn(tasks);

        Map<String, Object> stats = taskService.getTaskStats();

        assertNotNull(stats);
        assertEquals(3L, stats.get("total"));
        assertEquals(1L, stats.get("todo"));
        assertEquals(1L, stats.get("inProgress"));
        assertEquals(1L, stats.get("completed"));
        assertEquals(1L, stats.get("highPriority"));
    }
}
