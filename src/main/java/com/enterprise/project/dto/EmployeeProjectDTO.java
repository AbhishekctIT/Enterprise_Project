package com.enterprise.project.dto;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeProjectDTO {
    private Long employeeId;
    private String employeeName;
    private String employeeEmail;
    private Long projectId;
    private String projectName;
    private Date projectStartDate;
    private Date projectEndDate;
    private String projectStatus;

}
