package com.swayam.taskmanager.controller;

import com.swayam.taskmanager.dto.AuthRequest;
import com.swayam.taskmanager.dto.AuthResponse;
import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.BadRequestException;
import com.swayam.taskmanager.exception.DuplicateResourceException;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.UserRepo;
import com.swayam.taskmanager.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Endpoints for user registration, login, and profile retrieval")
public class AuthController {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Creates a new user account and returns a JWT token along with user details")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody AuthRequest request) {

        if (request.getUserName() == null || request.getUserName().trim().isEmpty()) {
            throw new BadRequestException("Username is required");
        }

        if (userRepo.existsByEmail(request.getEmail().trim().toLowerCase())) {
            throw new DuplicateResourceException("Email is already registered");
        }

        if (userRepo.existsByUserName(request.getUserName().trim())) {
            throw new DuplicateResourceException("Username is already taken");
        }

        User user = new User();
        user.setUserName(request.getUserName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.USER);

        User savedUser = userRepo.save(user);

        String token = jwtUtil.generateToken(savedUser.getUserName());

        AuthResponse response = new AuthResponse(
                token,
                "User registered successfully!",
                savedUser.getId(),
                savedUser.getUserName(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    @Operation(summary = "Authenticate user", description = "Validates user credentials and returns a JWT token along with user details")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {

        String email = request.getEmail() != null ? request.getEmail().trim().toLowerCase() : "";
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getUserName());

        AuthResponse response = new AuthResponse(
                token,
                "Login successful!",
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }

    // ================= GET CURRENT USER =================
    @GetMapping("/me")
    @Operation(summary = "Get current authenticated user", description = "Retrieves information about the currently logged in user")
    public ResponseEntity<AuthResponse> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BadCredentialsException("User is not authenticated");
        }

        String username = authentication.getName();
        User user = userRepo.findByUserName(username);
        if (user == null) {
            user = userRepo.findByEmail(username)
                    .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        }

        AuthResponse response = new AuthResponse(
                null,
                "User profile retrieved successfully",
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }
}
