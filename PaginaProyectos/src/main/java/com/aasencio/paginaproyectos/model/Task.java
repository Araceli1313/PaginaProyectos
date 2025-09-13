package com.aasencio.paginaproyectos.model;

import java.io.Serializable;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

public class Task implements Serializable {
    private Long id;
    private Long projectId;

    @NotBlank
    private String title;

    private Priority priority = Priority.MEDIUM;
    private LocalDate dueDate = LocalDate.now();
    private boolean done;
    private String notes;

    public enum Priority {
        LOW("Baja"),
        MEDIUM("Media"),
        HIGH("Alta");

        private final String label;

        Priority(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    // ===== Getters / Setters =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
