package com.enterprise.project.service.interfaces;

import com.enterprise.project.entity.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    List<Department> getAllDepartments();

    public Optional<Department> getDepartmentById(Long departmentId);

    public Department createDepartment(Department department);

    public Department updateDepartment(Long id, Department departmentDetails);

    public boolean deleteDepartment(Long id);

    public Integer getEmployeeCountByDepartment(Long id);

}
