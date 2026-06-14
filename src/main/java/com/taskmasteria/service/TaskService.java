package com.taskmasteria.service;

import java.util.List;

import com.taskmasteria.entity.Task;
import com.taskmasteria.entity.Task.Status;

public interface TaskService {

    List<Task> findAll();

    List<Task> search(String query);

    List<Task> findByStatus(Status status);

    Task findById(Long id);

    Task save(Task task);

    void deleteById(Long id);

    long countAll();

    long countByStatus(Status status);
}
