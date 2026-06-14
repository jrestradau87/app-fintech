package com.taskmasteria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taskmasteria.entity.Task;
import com.taskmasteria.entity.Task.Status;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatusOrderByDueDateAsc(Status status);

    List<Task> findByTitleContainingIgnoreCaseOrderByDueDateAsc(String title);

    long countByStatus(Status status);
}
