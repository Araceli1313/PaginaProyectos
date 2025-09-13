package com.aasencio.paginaproyectos.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;

/**
 * Entidad Project (se almacena en memoria en ProjectRepository).
 */
public class Project implements Serializable {

    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String owner;

    private Status status = Status.ACTIVE;

    private LocalDateTime createdAt = LocalDateTime.now();

    private String description;

    public enum Status {
        ACTIVE("Activo"),
        ON_HOLD("En pausa"),
        DONE("Finalizado");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    // ===== Getters / Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
