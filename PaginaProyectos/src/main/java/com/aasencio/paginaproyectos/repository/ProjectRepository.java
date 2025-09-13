package com.aasencio.paginaproyectos.repository;

import com.aasencio.paginaproyectos.model.Project;
import com.aasencio.paginaproyectos.model.Project.Status;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProjectRepository {
    private final Map<Long, Project> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    @PostConstruct
    public void init() {
        create(sample("Intranet", "Ana", Status.ACTIVE, "Portal interno"));
        create(sample("Sitio Público", "Luis", Status.ON_HOLD, "Web institucional"));
        create(sample("Mobile App", "Karla", Status.ACTIVE, "App clientes"));
    }

    private Project sample(String name, String owner, Status status, String desc){
        Project p = new Project();
        p.setName(name); p.setOwner(owner); p.setStatus(status); p.setDescription(desc);
        return p;
    }

    public List<Project> findAll() { return new ArrayList<>(data.values()); }

    public Optional<Project> findById(Long id){ return Optional.ofNullable(data.get(id)); }

    public Optional<Project> findByName(String name){
        return data.values().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public Project create(Project p){
        long id = seq.incrementAndGet();
        p.setId(id);
        data.put(id, p);
        return p;
    }

    public Project update(Project p){
        data.put(p.getId(), p);
        return p;
    }

    public void delete(Long id){ data.remove(id); }

    public List<Project> filter(String q, Status status){
        return data.values().stream()
                .filter(p -> q == null || q.isBlank()
                        || p.getName().toLowerCase().contains(q.toLowerCase())
                        || p.getOwner().toLowerCase().contains(q.toLowerCase()))
                .filter(p -> status == null || p.getStatus() == status)
                .collect(Collectors.toList());
    }
}
