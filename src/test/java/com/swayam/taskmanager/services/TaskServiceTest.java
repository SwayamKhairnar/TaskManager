package com.swayam.taskmanager.services;

import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.dto.TaskResponseDto;
import com.swayam.taskmanager.entity.Task;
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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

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
        // 1. Create test users
        testUser = User.builder()
                .id(1)
                .userName("testuser")
                .role(User.Role.USER)
                .build();

        otherUser = User.builder()
                .id(2)
                .userName("otheruser")
                .role(User.Role.USER)
                .build();

        // 2. Mock the Security Context (Simulation of a logged-in user)
        Authentication authentication = mock(Authentication.class);
        SecurityContext securityContext = mock(SecurityContext.class);
        
        when(authentication.getName()).thenReturn("testuser");
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);

        // 3. Stub the user search
        lenient().when(userRepo.findByUserName("testuser")).thenReturn(testUser);
    }

    @Test
    void createTask_ShouldAssignToAuthenticatedUser() {
        // Arrange
        TaskRequestDto dto = new TaskRequestDto();
        dto.setTitle("Test Task");
        dto.setDescription("Test Description");

        when(taskRepo.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        TaskResponseDto response = taskService.createTask(dto);

        // Assert
        assertNotNull(response);
        assertEquals("Test Task", response.getTitle());
        assertEquals(1, response.getUserId()); // Matches testUser.id
        verify(taskRepo).save(any(Task.class));
    }

    @Test
    void deleteTask_ShouldThrowException_WhenUserIsNotOwner() {
        // Arrange
        Task taskOwnedByOther = Task.builder()
                .id(100)
                .title("Hidden Task")
                .user(otherUser)
                .build();

        when(taskRepo.findById(100)).thenReturn(Optional.of(taskOwnedByOther));

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            taskService.deleteTask(100);
        });

        // Verify that repo.delete() was NEVER called because of the security check
        verify(taskRepo, never()).delete(any(Task.class));
    }

    @Test
    void deleteTask_ShouldSucceed_WhenUserIsOwner() {
        // Arrange
        Task taskOwnedByMe = Task.builder()
                .id(1)
                .title("My Task")
                .user(testUser)
                .build();

        when(taskRepo.findById(1)).thenReturn(Optional.of(taskOwnedByMe));

        // Act
        taskService.deleteTask(1);

        // Assert
        verify(taskRepo).delete(taskOwnedByMe);
    }
}
