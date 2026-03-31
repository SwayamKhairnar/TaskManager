package com.swayam.taskmanager.dto;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class AuthRequest {
    private String userName;
    private String email;
    private String password;
}

