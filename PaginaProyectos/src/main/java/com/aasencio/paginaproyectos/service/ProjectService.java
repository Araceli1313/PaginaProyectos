package com.aasencio.paginaproyectos.service;

import com.aasencio.paginaproyectos.model.Project;
import com.aasencio.paginaproyectos.repository.ProjectRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ProjectService {
    @Inject
    ProjectRepository repo;

    public List<Project> list(String q, Project.Status status){
        return repo.filter(q, status);
    }

    public Project save(Project p){
        repo.findByName(p.getName()).ifPresent(existing -> {
            if (p.getId() == null || !existing.getId().equals(p.getId()))
                throw new IllegalArgumentException("El nombre del proyecto ya existe");
        });
        return p.getId() == null ? repo.create(p) : repo.update(p);
    }

    public void delete(Long id){ repo.delete(id); }
}
