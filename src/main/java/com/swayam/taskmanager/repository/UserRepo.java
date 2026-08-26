package com.swayam.taskmanager.repository;

import com.swayam.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);

    User findByUserName(String username);

    boolean existsByEmail(String email);

    boolean existsByUserName(String username);
}