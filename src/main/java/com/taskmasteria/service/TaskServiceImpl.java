package com.taskmasteria.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmasteria.entity.Task;
import com.taskmasteria.entity.Task.Status;
import com.taskmasteria.repository.TaskRepository;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return findAll();
        }
        return taskRepository.findByTitleContainingIgnoreCaseOrderByDueDateAsc(query.trim());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> findByStatus(Status status) {
        return taskRepository.findByStatusOrderByDueDateAsc(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe una tarea con id " + id));
    }

    @Override
    public Task save(Task task) {
        if (task.getPriority() == null) {
            task.setPriority(Task.suggestPriority(task.getDueDate()));
        }
        return taskRepository.save(task);
    }

    @Override
    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public long countAll() {
        return taskRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatus(Status status) {
        return taskRepository.countByStatus(status);
    }

}
