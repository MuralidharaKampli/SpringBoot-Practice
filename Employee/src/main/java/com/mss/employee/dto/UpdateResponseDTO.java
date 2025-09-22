package com.mss.employee.dto;

import lombok.Data;

@Data
public class UpdateResponseDTO {
	private String message;
	private EmployeeUpdateResponseDTO response;
}
