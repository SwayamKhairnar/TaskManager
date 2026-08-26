package com.swayam.taskmanager.dto;

import com.swayam.taskmanager.entity.User.Role;

import java.time.LocalDateTime;

public class UserResponseDto {

    private Integer id;
    private String userName;
    private String email;
    private Role role;
    private LocalDateTime createdAt;

    public UserResponseDto() {
    }

    public UserResponseDto(Integer id, String userName, String email, Role role, LocalDateTime createdAt) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.role = role;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static UserResponseDtoBuilder builder() {
        return new UserResponseDtoBuilder();
    }

    public static class UserResponseDtoBuilder {
        private Integer id;
        private String userName;
        private String email;
        private Role role;
        private LocalDateTime createdAt;

        public UserResponseDtoBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        public UserResponseDtoBuilder userName(String userName) {
            this.userName = userName;
            return this;
        }

        public UserResponseDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserResponseDtoBuilder role(Role role) {
            this.role = role;
            return this;
        }

        public UserResponseDtoBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public UserResponseDto build() {
            return new UserResponseDto(id, userName, email, role, createdAt);
        }
    }
}
