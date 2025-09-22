package com.mss.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mss.employee.dto.RequestDTO;
import com.mss.employee.dto.UpdateRequestDTO;
import com.mss.employee.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	
	@PostMapping("/save")
	public ResponseEntity<Object> addEmployee(@RequestBody RequestDTO request){
		return service.addEmployee(request.getRequest());
	}
	
	@PutMapping("/update/{userID}")
	public ResponseEntity<Object> updateEmployee(@PathVariable String userID, @RequestBody UpdateRequestDTO request){
		return service.updateEmployee(userID, request.getRequest());
	}
	
	@DeleteMapping("/delete/{userID}")
	public ResponseEntity<Object> deleteEmployee(@PathVariable String userID){
		return service.deleteEmployee(userID);
	}
}
