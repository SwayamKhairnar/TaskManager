package com.swayam.taskmanager.dto;

import com.swayam.taskmanager.entity.Task.Priority;
import com.swayam.taskmanager.entity.Task.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskRequestDto {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private Status status;

    private Priority priority;

    private LocalDate dueDate;

    public TaskRequestDto() {
    }

    public TaskRequestDto(String title, String description, Status status, Priority priority, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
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

    public static TaskRequestDtoBuilder builder() {
        return new TaskRequestDtoBuilder();
    }

    public static class TaskRequestDtoBuilder {
        private String title;
        private String description;
        private Status status;
        private Priority priority;
        private LocalDate dueDate;

        public TaskRequestDtoBuilder title(String title) {
            this.title = title;
            return this;
        }

        public TaskRequestDtoBuilder description(String description) {
            this.description = description;
            return this;
        }

        public TaskRequestDtoBuilder status(Status status) {
            this.status = status;
            return this;
        }

        public TaskRequestDtoBuilder priority(Priority priority) {
            this.priority = priority;
            return this;
        }

        public TaskRequestDtoBuilder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public TaskRequestDto build() {
            return new TaskRequestDto(title, description, status, priority, dueDate);
        }
    }
}