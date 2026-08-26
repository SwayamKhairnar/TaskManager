package com.swayam.taskmanager;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.swayam.taskmanager.dto.AuthRequest;
import com.swayam.taskmanager.dto.AuthResponse;
import com.swayam.taskmanager.dto.TaskRequestDto;
import com.swayam.taskmanager.entity.Task.Priority;
import com.swayam.taskmanager.entity.Task.Status;
import com.swayam.taskmanager.repository.TaskRepo;
import com.swayam.taskmanager.repository.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TaskIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private ObjectMapper objectMapper;

    private String user1Token;
    private String user2Token;

    @BeforeEach
    void setUp() throws Exception {
        String uid1 = UUID.randomUUID().toString().substring(0, 8);
        String uid2 = UUID.randomUUID().toString().substring(0, 8);

        // Register User 1
        AuthRequest req1 = new AuthRequest("user_" + uid1, "u1_" + uid1 + "@example.com", "password123");
        MvcResult res1 = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req1)))
                .andExpect(status().isCreated())
                .andReturn();
        AuthResponse authRes1 = objectMapper.readValue(res1.getResponse().getContentAsString(), AuthResponse.class);
        user1Token = "Bearer " + authRes1.getToken();

        // Register User 2
        AuthRequest req2 = new AuthRequest("user_" + uid2, "u2_" + uid2 + "@example.com", "password123");
        MvcResult res2 = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req2)))
                .andExpect(status().isCreated())
                .andReturn();
        AuthResponse authRes2 = objectMapper.readValue(res2.getResponse().getContentAsString(), AuthResponse.class);
        user2Token = "Bearer " + authRes2.getToken();
    }

    @Test
    void completeTaskLifecycle_AndUserIsolation() throws Exception {
        // 1. Create Task for User 1
        TaskRequestDto taskReq = new TaskRequestDto();
        taskReq.setTitle("User 1 Project Setup");
        taskReq.setDescription("Initial Spring Boot configuration");
        taskReq.setStatus(Status.TODO);
        taskReq.setPriority(Priority.HIGH);
        taskReq.setDueDate(LocalDate.now().plusDays(3));

        MvcResult createResult = mockMvc.perform(post("/tasks")
                        .header("Authorization", user1Token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(taskReq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("User 1 Project Setup"))
                .andExpect(jsonPath("$.status").value("TODO"))
                .andExpect(jsonPath("$.priority").value("HIGH"))
                .andReturn();

        Integer taskId = objectMapper.readTree(createResult.getResponse().getContentAsString()).get("id").asInt();

        // 2. User 1 can view the task
        mockMvc.perform(get("/tasks/" + taskId)
                        .header("Authorization", user1Token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("User 1 Project Setup"));

        // 3. User 2 CANNOT view User 1's task (Authorization check -> 404)
        mockMvc.perform(get("/tasks/" + taskId)
                        .header("Authorization", user2Token))
                .andExpect(status().isNotFound());

        // 4. User 2 CANNOT edit User 1's task
        TaskRequestDto hackAttempt = new TaskRequestDto();
        hackAttempt.setTitle("Hacked Title");
        mockMvc.perform(put("/tasks/" + taskId)
                        .header("Authorization", user2Token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(hackAttempt)))
                .andExpect(status().isNotFound());

        // 5. User 1 can search and filter tasks
        mockMvc.perform(get("/tasks?search=Project&status=TODO&priority=HIGH")
                        .header("Authorization", user1Token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.content[0].title").value("User 1 Project Setup"));

        // 6. User 2's task list is empty
        mockMvc.perform(get("/tasks")
                        .header("Authorization", user2Token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(0));

        // 7. User 1 can update the task
        taskReq.setTitle("Updated Task Title");
        taskReq.setStatus(Status.COMPLETED);
        mockMvc.perform(put("/tasks/" + taskId)
                        .header("Authorization", user1Token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(taskReq)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task Title"))
                .andExpect(jsonPath("$.status").value("COMPLETED"));

        // 8. User 1 can check stats
        mockMvc.perform(get("/tasks/stats")
                        .header("Authorization", user1Token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.completed").value(1));

        // 9. User 1 can delete the task
        mockMvc.perform(delete("/tasks/" + taskId)
                        .header("Authorization", user1Token))
                .andExpect(status().isNoContent());

        // 10. Task is now deleted (soft delete prevents retrieval)
        mockMvc.perform(get("/tasks/" + taskId)
                        .header("Authorization", user1Token))
                .andExpect(status().isNotFound());
    }

    @Test
    void unauthenticatedAccess_ShouldFail() throws Exception {
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isForbidden());
    }
}
