package com.swayam.taskmanager.services;

import com.swayam.taskmanager.dto.UserRequestDto;
import com.swayam.taskmanager.dto.UserResponseDto;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    //  CREATE
    public UserResponseDto createUser(UserRequestDto dto) {

        User user = toEntity(dto);
        User savedUser = userRepo.save(user);

        return toResponseDTO(savedUser);
    }

    // GET ALL
    public List<UserResponseDto> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    //  GET BY ID
    public UserResponseDto getUser(Integer id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return toResponseDTO(user);
    }

    // 🔹 Mapping
    private User toEntity(UserRequestDto dto) {
        return User.builder()
                .userName(dto.getUserName())
                .email(dto.getEmail())
                .role(User.Role.USER)
                .password(dto.getPassword())
                .build();
    }

    private UserResponseDto toResponseDTO(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .build();
    }
}