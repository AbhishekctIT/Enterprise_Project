package com.enterprise.project.service.impl;

import com.enterprise.project.entity.Project;
import com.enterprise.project.service.interfaces.*;
import com.enterprise.project.enums.ProjectStatus;
import com.enterprise.project.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository repository;

    public List<Project> getAllProjects() {
        return repository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return repository.findById(id);
    }

    public Project createProject(Project project) {
        return repository.save(project);
    }

    public Project updateProject(Long id, Project projectDetails) {
        Optional<Project> optionalProject = repository.findById(id);
        if (optionalProject.isPresent()) {
            Project project = optionalProject.get();
            project.setName(projectDetails.getName());
            project.setDescription(projectDetails.getDescription());
            project.setStatus(projectDetails.getStatus());
            project.setStartDate(projectDetails.getStartDate());
            project.setEndDate(projectDetails.getEndDate());
            project.setEmployees(projectDetails.getEmployees());
            return repository.save(project);
        }
        return null;
    }

    public boolean deleteProject(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return repository.findByStatus(status);
    }

    public List<Object[]> getProjectsWithEmployeeCount() {
        return repository.findProjectsWithEmployeeCount();
    }

    public List<Project> getProjectsByEmployeeId(Long employeeId) {
        return repository.findProjectsByEmployeeId(employeeId);
    }
}
