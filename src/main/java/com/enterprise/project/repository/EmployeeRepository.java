package com.enterprise.project.repository;

import com.enterprise.project.dto.EmployeeDepartmentDTO;
import com.enterprise.project.dto.EmployeeProjectDTO;
import com.enterprise.project.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    @Query("SELECT new com.enterprise.project.dto.EmployeeDepartmentDTO(e.id, e.firstName, e.lastName, " +
            "e.email, e.position, d.name) FROM Employee e LEFT JOIN e.department d")
    List<EmployeeDepartmentDTO> findAllEmployeeWithDepartment();

    @Query("SELECT new com.enterprise.project.dto.EmployeeDepartmentDTO(e.id, e.firstName, e.lastName, " +
            "e.email, e.position, d.name) FROM Employee e JOIN e.department d WHERE d.id = :departmentId")
    List<EmployeeDepartmentDTO> findEmployeesByDepartment(Long departmentId);

    @Query("SELECT new com.enterprise.project.dto.EmployeeProjectDTO(e.id, CONCAT(e.firstName, ' ', e.lastName), " +
            "e.email, p.id, p.name, p.startDate, p.endDate, p.status) " +
            "FROM Employee e JOIN e.projects p WHERE e.id = :employeeId")
    List<EmployeeProjectDTO> findEmployeeProjects(@Param("employeeId") Long employeeId);
}
