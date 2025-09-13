package com.aasencio.paginaproyectos.service;

import com.aasencio.paginaproyectos.model.Task;
import com.aasencio.paginaproyectos.repository.TaskRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class TaskService {
    @Inject
    TaskRepository repo;

    public List<Task> listByProject(Long projectId, Task.Priority pr){
        return repo.filterByProject(projectId, pr);
    }

    public Task save(Task t){
        if (t.getDueDate() != null && t.getDueDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de vencimiento no puede ser pasada");
        return t.getId() == null ? repo.create(t) : repo.update(t);
    }

    public void delete(Long id){ repo.delete(id); }

    public boolean isOverdue(Task t){
        return !t.isDone() && t.getDueDate() != null && t.getDueDate().isBefore(LocalDate.now());
    }
}

