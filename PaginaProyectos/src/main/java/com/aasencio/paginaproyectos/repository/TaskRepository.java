package com.aasencio.paginaproyectos.repository;

import com.aasencio.paginaproyectos.model.Task;
import com.aasencio.paginaproyectos.model.Task.Priority;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@ApplicationScoped
public class TaskRepository {
    private final Map<Long, Task> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    @PostConstruct
    public void init(){
        create(taskOf(1L, "Definir alcance", Priority.HIGH, 2));
        create(taskOf(1L, "Armar mockups", Priority.MEDIUM, 5));
        create(taskOf(2L, "Revisión SEO", Priority.LOW, 7));
        create(taskOf(3L, "Módulo login", Priority.HIGH, 3));
    }

    private Task taskOf(Long projectId, String title, Priority pr, int plusDays){
        Task t = new Task();
        t.setProjectId(projectId);
        t.setTitle(title);
        t.setPriority(pr);
        t.setDueDate(LocalDate.now().plusDays(plusDays));
        return t;
    }

    public List<Task> findByProject(Long projectId){
        return data.values().stream()
                .filter(t -> Objects.equals(t.getProjectId(), projectId))
                .collect(Collectors.toList());
    }

    public Task create(Task t){
        long id = seq.incrementAndGet();
        t.setId(id);
        data.put(id, t);
        return t;
    }

    public Task update(Task t){
        data.put(t.getId(), t);
        return t;
    }

    public void delete(Long id){ data.remove(id); }

    public List<Task> filterByProject(Long projectId, Priority priority){
        return findByProject(projectId).stream()
                .filter(t -> priority == null || t.getPriority() == priority)
                .collect(Collectors.toList());
    }
}
