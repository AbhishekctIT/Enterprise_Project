package com.enterprise.project.service.interfaces;

import com.enterprise.project.entity.Project;
import com.enterprise.project.enums.ProjectStatus;

import java.util.List;
import java.util.Optional;

public interface ProjectService {
    List<Project> getAllProjects();

    Optional<Project> getProjectById(Long id);

    Project createProject(Project project);

    Project updateProject(Long id, Project projectDetails);

    boolean deleteProject(Long id);

    List<Project> getProjectsByStatus(ProjectStatus status);

    List<Object[]> getProjectsWithEmployeeCount();

    List<Project> getProjectsByEmployeeId(Long employeeId);
}
