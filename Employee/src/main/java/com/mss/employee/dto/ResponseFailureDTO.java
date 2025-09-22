package com.mss.employee.dto;

import lombok.Data;

@Data
public class ResponseFailureDTO {
	private String message;
	private EmployeeResponseFailureDTO response;
}
