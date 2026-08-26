package com.swayam.taskmanager.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDto {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String userName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public UserRequestDto() {
    }

    public UserRequestDto(String userName, String email, String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static UserRequestDtoBuilder builder() {
        return new UserRequestDtoBuilder();
    }

    public static class UserRequestDtoBuilder {
        private String userName;
        private String email;
        private String password;

        public UserRequestDtoBuilder userName(String userName) {
            this.userName = userName;
            return this;
        }

        public UserRequestDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserRequestDtoBuilder password(String password) {
            this.password = password;
            return this;
        }

        public UserRequestDto build() {
            return new UserRequestDto(userName, email, password);
        }
    }
}