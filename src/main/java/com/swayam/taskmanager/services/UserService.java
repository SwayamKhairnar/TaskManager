package com.swayam.taskmanager.services;

import com.swayam.taskmanager.entity.User;
import com.swayam.taskmanager.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    public User createUser(User user) {
        if(userRepo.findByEmail(user.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUser(Integer id) {
        return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }
}