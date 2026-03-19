package com.swayam.taskmanager.services;

import com.swayam.taskmanager.entity.Task;
import com.swayam.taskmanager.repository.TaskRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepo tskRepo;

    public TaskService(TaskRepo tskRepo){
        this.tskRepo = tskRepo;
    }

    public Task createTask(Task task) {
        return tskRepo.save(task);
    }

    public List<Task> getTasks() {
        return tskRepo.findAll();
    }

    public Optional<Task> getTask(Integer id) {
        return tskRepo.findById(id);
    }

    public Task editTask(Task task) {
        return tskRepo.save(task);
    }
}