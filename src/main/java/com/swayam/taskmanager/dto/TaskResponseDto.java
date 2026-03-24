package com.swayam.taskmanager.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponseDto {

    private Integer id;
    private String title;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private Integer userId;
}