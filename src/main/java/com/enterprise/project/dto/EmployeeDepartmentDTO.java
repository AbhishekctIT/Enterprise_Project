package com.enterprise.project.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDepartmentDTO {

    private Long employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    private String departmentName;

}
