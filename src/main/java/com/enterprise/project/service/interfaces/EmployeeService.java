package com.enterprise.project.service.interfaces;

import com.enterprise.project.dto.EmployeeDepartmentDTO;
import com.enterprise.project.dto.EmployeeProjectDTO;
import com.enterprise.project.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {


     List<Employee> getAllEmployees();

     Optional<Employee> getEmployeeById(Long id);

     Employee createEmployee(Employee employee);

     Employee updateEmployee(Long id,Employee employeeDetails);

     boolean deleteEmployee(Long id);

     List<EmployeeDepartmentDTO>getAllEmployeesWithDepartment();

     List<EmployeeDepartmentDTO>getEmployeesByDepartment(Long departmentId);

     List<EmployeeProjectDTO> getEmployeeProjects(Long employeeId) ;
}
