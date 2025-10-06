package com.enterprise.project.controller;

import com.enterprise.project.dto.EmployeeDepartmentDTO;
import com.enterprise.project.dto.EmployeeProjectDTO;
import com.enterprise.project.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private com.enterprise.project.service.interfaces.EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id
    ) {
        Optional<Employee> optionalEmployee = employeeService.getEmployeeById(id);
        return optionalEmployee.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());


    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,
                                                   @RequestBody Employee employee) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        if (updatedEmployee != null) {
            return ResponseEntity.ok(updatedEmployee);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        if (employeeService.deleteEmployee(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/with-department")
    public List<EmployeeDepartmentDTO> getEmployeesWithDepartment(@PathVariable Long departmentId) {

        return employeeService.getEmployeesByDepartment(departmentId);
    }

    @GetMapping("/department/{departmentId}")
    public List<EmployeeDepartmentDTO> getEmployeesByDepartment(@PathVariable Long departmentId) {
        return employeeService.getEmployeesByDepartment(departmentId);
    }

    @GetMapping("/{id}/projects")
    public List<EmployeeProjectDTO> getEmployeeProjects(@PathVariable Long employeeId) {
//        return employeeService.getEmployeeProjects(id);
        return employeeService.getEmployeeProjects(employeeId);
    }
}
