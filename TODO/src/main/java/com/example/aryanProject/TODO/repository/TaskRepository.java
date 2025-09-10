package com.example.aryanProject.TODO.repository;

import com.example.aryanProject.TODO.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}

