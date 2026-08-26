package com.swayam.taskmanager.dto;

import com.swayam.taskmanager.entity.Task.Priority;
import com.swayam.taskmanager.entity.Task.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TaskResponseDto {

    private Integer id;
    private String title;
    private String description;
    private Status status;
    private Priority priority;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer userId;
    private String userName;

    public TaskResponseDto() {
    }

    public TaskResponseDto(Integer id, String title, String description, Status status, Priority priority, LocalDate dueDate, LocalDateTime createdAt, LocalDateTime updatedAt, Integer userId, String userName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.userId = userId;
        this.userName = userName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public static TaskResponseDtoBuilder builder() {
        return new TaskResponseDtoBuilder();
    }

    public static class TaskResponseDtoBuilder {
        private Integer id;
        private String title;
        private String description;
        private Status status;
        private Priority priority;
        private LocalDate dueDate;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private Integer userId;
        private String userName;

        public TaskResponseDtoBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        public TaskResponseDtoBuilder title(String title) {
            this.title = title;
            return this;
        }

        public TaskResponseDtoBuilder description(String description) {
            this.description = description;
            return this;
        }

        public TaskResponseDtoBuilder status(Status status) {
            this.status = status;
            return this;
        }

        public TaskResponseDtoBuilder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        public TaskResponseDtoBuilder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public TaskResponseDtoBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public TaskResponseDtoBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public TaskResponseDtoBuilder userId(Integer userId) {
            this.userId = userId;
            return this;
        }

        public TaskResponseDtoBuilder userName(String userName) {
            this.userName = userName;
            return this;
        }

        public TaskResponseDto build() {
            return new TaskResponseDto(id, title, description, status, priority, dueDate, createdAt, updatedAt, userId, userName);
        }
    }
}