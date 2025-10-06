package com.enterprise.project.service.impl;

import com.enterprise.project.dto.EmployeeDepartmentDTO;
import com.enterprise.project.dto.EmployeeProjectDTO;
import com.enterprise.project.entity.Employee;
import com.enterprise.project.repository.EmployeeRepository;
import com.enterprise.project.service.interfaces.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee>getAllEmployees(){
        return repository.findAll();
    }

    public Optional<Employee>getEmployeeById(Long id){
        return repository.findById(id);
    }

    public Employee createEmployee(Employee employee){
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id,Employee employeeDetails){
        Optional<Employee> optionalEmployee = repository.findById(id);
        if (optionalEmployee.isPresent()){
            Employee employee = optionalEmployee.get();
            employee.setFirstName(employeeDetails.getFirstName());
            employee.setLastName(employeeDetails.getLastName());
            employee.setEmail(employeeDetails.getEmail());
            employee.setPosition(employeeDetails.getPosition());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setProjects(employeeDetails.getProjects());
            return repository.save(employee);
        }
        return null;
    }

    public boolean deleteEmployee(Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<EmployeeDepartmentDTO>getAllEmployeesWithDepartment(){
        return repository.findAllEmployeeWithDepartment();
    }

    public List<EmployeeDepartmentDTO>getEmployeesByDepartment(Long departmentId){
        return repository.findEmployeesByDepartment(departmentId);
    }

    public List<EmployeeProjectDTO> getEmployeeProjects(Long employeeId) {
        return repository.findEmployeeProjects(employeeId);
    }
}
