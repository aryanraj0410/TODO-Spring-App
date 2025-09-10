package com.example.aryanProject.TODO.service;

import com.example.aryanProject.TODO.model.Task;
import com.example.aryanProject.TODO.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public Task updateTask(Long id, Task newTask) {
        return repository.findById(id).map(task -> {
            task.setTitle(newTask.getTitle());
            task.setCompleted(newTask.isCompleted());
            return repository.save(task);
        }).orElse(null);
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }
}
