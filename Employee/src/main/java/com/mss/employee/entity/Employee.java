package com.mss.employee.entity;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "M_EMP_MASTER")
public class Employee {
	private String name;
	@Id
	private String userID;
	@Column(unique = true)
	private Integer employeeID;
	@Column(unique = true)
	private String emailID;
	@Column(unique = true)
	private Long phone;
	private String password;
	private Character delFlg;
	private String createdAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME);
	private String modifiedAt = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME);
}
