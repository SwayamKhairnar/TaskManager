package com.swayam.taskmanager.dto;

public class AuthResponse {

    private String token;
    private String type = "Bearer";
    private Integer id;
    private String userName;
    private String email;
    private String role;
    private String message;

    public AuthResponse() {
    }

    public AuthResponse(String message) {
        this.message = message;
    }

    public AuthResponse(String token, Integer id, String userName, String email, String role) {
        this.token = token;
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public AuthResponse(String token, String message, Integer id, String userName, String email, String role) {
        this.token = token;
        this.message = message;
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
