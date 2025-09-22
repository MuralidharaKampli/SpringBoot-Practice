package com.mss.employee.dto;

import lombok.Data;

@Data
public class EmployeeRequestDTO {
	private String name;
	private Integer employeeID;
	private String emailID;
	private Long phone;
	private String password;
}
