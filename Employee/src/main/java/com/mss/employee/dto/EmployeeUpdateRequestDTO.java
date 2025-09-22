package com.mss.employee.dto;

import lombok.Data;

@Data
public class EmployeeUpdateRequestDTO {
	private String emailID;
	private Long phone;
	private String password;
}
