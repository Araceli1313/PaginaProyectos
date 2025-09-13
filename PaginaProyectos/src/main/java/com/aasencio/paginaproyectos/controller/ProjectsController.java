package com.aasencio.paginaproyectos.controller;

import com.aasencio.paginaproyectos.model.Project;
import com.aasencio.paginaproyectos.model.Task;
import com.aasencio.paginaproyectos.service.ProjectService;
import com.aasencio.paginaproyectos.service.TaskService;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class ProjectsController implements Serializable {

    @Inject
    private ProjectService projectService;

    @Inject
    private TaskService taskService;

    private String query;
    private Project.Status statusFilter;

    private List<Project> projects;
    private Project selected = new Project();

    private List<Task> tasks = new ArrayList<>();
    private Task.Priority taskPriorityFilter;
    private Task selectedTask = new Task();

    @PostConstruct
    public void init() {
        refreshProjects();
    }

    public void refreshProjects() {
        projects = projectService.list(query, statusFilter);
    }

    public void openNew() {
        selected = new Project();
    }

    public void saveProject() {
        try {
            projectService.save(selected);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto guardado", selected.getName()));
            refreshProjects();
        } catch (IllegalArgumentException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage(), null));
        }
    }

    public void deleteProject(Project p) {
        projectService.delete(p.getId());
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Proyecto eliminado", p.getName()));
        refreshProjects();
    }

    public void loadTasks(Project p) {
        this.selected = p;
        this.tasks = taskService.listByProject(p.getId(), taskPriorityFilter);
    }

    public void filterTasks() {
        if (selected != null && selected.getId() != null) {
            this.tasks = taskService.listByProject(selected.getId(), taskPriorityFilter);
        }
    }

    public void openNewTask() {
        selectedTask = new Task();
        selectedTask.setProjectId(selected.getId());
    }

    public void saveTask() {
        try {
            taskService.save(selectedTask);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Tarea guardada", selectedTask.getTitle()));
            filterTasks();
        } catch (IllegalArgumentException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage(), null));
        }
    }

    public void toggleDone(Task t) {
        t.setDone(!t.isDone());
        taskService.save(t);
        filterTasks();
    }

    public void deleteTask(Task t) {
        taskService.delete(t.getId());
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Tarea eliminada", t.getTitle()));
        filterTasks();
    }

    public boolean isOverdue(Task t) { return taskService.isOverdue(t); }

    // getters & setters
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public Project.Status getStatusFilter() { return statusFilter; }
    public void setStatusFilter(Project.Status statusFilter) { this.statusFilter = statusFilter; }
    public List<Project> getProjects() { return projects; }
    public Project getSelected() { return selected; }
    public void setSelected(Project selected) { this.selected = selected; }
    public List<Task> getTasks() { return tasks; }
    public Task getSelectedTask() { return selectedTask; }
    public void setSelectedTask(Task selectedTask) { this.selectedTask = selectedTask; }
    public Task.Priority getTaskPriorityFilter() { return taskPriorityFilter; }
    public void setTaskPriorityFilter(Task.Priority taskPriorityFilter) { this.taskPriorityFilter = taskPriorityFilter; }
}
