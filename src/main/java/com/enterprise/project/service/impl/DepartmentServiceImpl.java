package com.enterprise.project.service.impl;

import com.enterprise.project.entity.Department;
import com.enterprise.project.repository.DepartmentRepository;
import com.enterprise.project.service.interfaces.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    public Optional<Department> getDepartmentById(Long departmentId) {
        return repository.findById(departmentId);
    }

    public Department createDepartment(Department department) {
        return repository.save(department);
    }

    public Department updateDepartment(Long id, Department departmentDetails) {
        Optional<Department> optionalDepartment = repository.findById(id);
        if (optionalDepartment.isPresent()) {
            Department department = optionalDepartment.get();
            department.setName(departmentDetails.getName());
            department.setDescription(departmentDetails.getDescription());
            repository.save(department);
        }
        return null;
    }

    public boolean deleteDepartment(Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public Integer getEmployeeCountByDepartment(Long id){
        return repository.getDepartmentEmployeeCount(id);
    }
}
