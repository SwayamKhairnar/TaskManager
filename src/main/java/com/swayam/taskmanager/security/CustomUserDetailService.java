package com.swayam.taskmanager.security;


import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.exception.ResourceNotFoundException;
import com.swayam.taskmanager.repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepo userRepo;

    public CustomUserDetailService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = userRepo.findByUserName(username);
        if (user == null) {
            user = userRepo.findByEmail(username).orElse(null);
        }

        if (user == null) {
            throw new UsernameNotFoundException("User not found with username or email: " + username);
        }

        String roleName = user.getRole() != null ? user.getRole().name() : "USER";

        return org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getUserName())
                .password(user.getPassword())
                .authorities("ROLE_" + roleName)
                .build();
    }
}
