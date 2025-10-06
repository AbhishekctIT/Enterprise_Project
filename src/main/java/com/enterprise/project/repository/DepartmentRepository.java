package com.enterprise.project.repository;

import com.enterprise.project.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {


    @Procedure(procedureName = "get_department_employee_count")
    Integer getDepartmentEmployeeCount(@Param("dept_id") Long departmentId);
}
