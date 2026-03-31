package com.swayam.taskmanager.repository;

import com.swayam.taskmanager.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {

    Page<Task> findByStatusAndUserId(Task.Status status, Integer userId, Pageable pageable);

    Page<Task> findByStatus(Task.Status status, Pageable pageable);

    Page<Task> findByUserId(Integer userId, Pageable pageable);
}