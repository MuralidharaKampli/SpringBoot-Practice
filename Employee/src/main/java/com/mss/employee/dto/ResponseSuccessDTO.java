package com.mss.employee.dto;

import lombok.Data;

@Data
public class ResponseSuccessDTO {
	private String message;
	private EmployeeResponseSuccessDTO response;
}
