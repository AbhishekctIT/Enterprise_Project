package com.enterprise.project.repository;

import com.enterprise.project.entity.Project;
import com.enterprise.project.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

   List<Project> findByStatus(ProjectStatus status);

   @Query("SELECT p, COUNT(e) FROM Project p LEFT JOIN p.employees e GROUP BY p")
   List<Object[]> findProjectsWithEmployeeCount();

   @Query("select p from Projects p join e.employees e where e.id = :employeeId")
   List<Project> findProjectsByEmployeeId(@Param("employeeId") Long employeeId);
}
