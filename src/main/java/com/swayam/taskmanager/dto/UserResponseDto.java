package com.swayam.taskmanager.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class UserResponseDto {

    private Integer id;
    private String userName;
    private String email;

}
