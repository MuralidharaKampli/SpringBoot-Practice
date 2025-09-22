package com.mss.employee.dto;

import lombok.Data;

@Data
public class EmployeeResponseFailureDTO {
	private Integer statusCode;
	private String reason;
}
