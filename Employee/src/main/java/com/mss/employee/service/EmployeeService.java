package com.mss.employee.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mss.employee.dto.EmployeeRequestDTO;
import com.mss.employee.dto.EmployeeResponseFailureDTO;
import com.mss.employee.dto.EmployeeResponseSuccessDTO;
import com.mss.employee.dto.EmployeeUpdateRequestDTO;
import com.mss.employee.dto.EmployeeUpdateResponseDTO;
import com.mss.employee.dto.ResponseFailureDTO;
import com.mss.employee.dto.ResponseSuccessDTO;
import com.mss.employee.dto.UpdateResponseDTO;
import com.mss.employee.entity.Employee;
import com.mss.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
	
	@Autowired
	private ModelMapper mapper;
	
	public ResponseEntity<Object> addEmployee(EmployeeRequestDTO requestDTO){
		Optional<Employee> empFound = repository.findByEmployeeID(requestDTO.getEmployeeID());
		ResponseFailureDTO failureDTO = new ResponseFailureDTO();
		ResponseSuccessDTO successDTO = new ResponseSuccessDTO();
		EmployeeResponseFailureDTO responseFailureDTO = new EmployeeResponseFailureDTO();
		EmployeeResponseSuccessDTO responseSuccessDTO = new EmployeeResponseSuccessDTO();
		
		if(empFound.isEmpty()) {
			Employee mappedEmp = mapper.map(requestDTO, Employee.class);
			mappedEmp.setDelFlg('N');
			mappedEmp.setUserID(createUserId(mappedEmp.getName(), mappedEmp.getEmployeeID()));
			
			Optional<Employee> emailFound = repository.findByEmailID(mappedEmp.getEmailID());
			if(emailFound.isPresent()) {
				responseFailureDTO.setStatusCode(HttpStatus.CONFLICT.value());
				responseFailureDTO.setReason("Email is duplicated");
				failureDTO.setResponse(responseFailureDTO);
				failureDTO.setMessage("Failure");
				return ResponseEntity.status(HttpStatus.CONFLICT).body(failureDTO);
			}
			Optional<Employee> phoneFound = repository.findByPhone(mappedEmp.getPhone());
			if(phoneFound.isPresent()) {
				responseFailureDTO.setStatusCode(HttpStatus.CONFLICT.value());
				responseFailureDTO.setReason("Phone number is duplicated");
				failureDTO.setResponse(responseFailureDTO);
				failureDTO.setMessage("Failure");
				return ResponseEntity.status(HttpStatus.CONFLICT).body(failureDTO);
			}
			
			Employee savedEmp = repository.save(mappedEmp);
			
			responseSuccessDTO.setStatusCode(HttpStatus.OK.value());
			responseSuccessDTO.setUserId(savedEmp.getUserID());
			successDTO.setResponse(responseSuccessDTO);
			successDTO.setMessage("Success");
			return ResponseEntity.status(HttpStatus.OK).body(successDTO);
		}else {
			responseFailureDTO.setStatusCode(HttpStatus.CONFLICT.value());
			responseFailureDTO.setReason("Employee id already exists");
			failureDTO.setResponse(responseFailureDTO);
			failureDTO.setMessage("Failure");
			return ResponseEntity.status(HttpStatus.CONFLICT).body(failureDTO);
		}
	}

	private String createUserId(String name, Integer employeeID) {
		return name.substring(0, 4).toUpperCase() + String.valueOf(employeeID).substring(0, 4);
	}
	
	public ResponseEntity<Object> updateEmployee(String userID, EmployeeUpdateRequestDTO requestDTO){
		Optional<Employee> empFound = repository.findByUserID(userID);
		ResponseFailureDTO failureDTO = new ResponseFailureDTO();
		UpdateResponseDTO updateDTO = new UpdateResponseDTO();
		EmployeeResponseFailureDTO responseFailureDTO = new EmployeeResponseFailureDTO();
		EmployeeUpdateResponseDTO updateResponseDTO = new EmployeeUpdateResponseDTO();
		
		try {
			if(empFound.isPresent()) {
				Employee employee = empFound.get();
				if(employee.getDelFlg() != 'Y') {
					employee.setEmailID(requestDTO.getEmailID());
					employee.setPhone(requestDTO.getPhone());
					employee.setPassword(requestDTO.getPassword());
					employee.setModifiedAt(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
					
					repository.save(employee);
					
					updateResponseDTO.setStatusCode(HttpStatus.OK.value());
					updateResponseDTO.setReason("Employee updated successful");
					updateDTO.setMessage("Success");
					updateDTO.setResponse(updateResponseDTO);
					return ResponseEntity.status(HttpStatus.OK).body(updateDTO);
				}else {
					updateResponseDTO.setStatusCode(HttpStatus.CONFLICT.value());
					updateResponseDTO.setReason("Employee update unsuccessful, Employee data is deleted");
					updateDTO.setMessage("Failed");
					updateDTO.setResponse(updateResponseDTO);
					return ResponseEntity.status(HttpStatus.CONFLICT).body(updateDTO);
				}
			}else {
				responseFailureDTO.setStatusCode(HttpStatus.NOT_FOUND.value());
				responseFailureDTO.setReason("User id not found");
				failureDTO.setResponse(responseFailureDTO);
				failureDTO.setMessage("Failure");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(failureDTO);
			}
		} catch (Exception e) {
			responseFailureDTO.setStatusCode(HttpStatus.CONFLICT.value());
			responseFailureDTO.setReason("Employee email id or phone number is duplicated");
			failureDTO.setResponse(responseFailureDTO);
			failureDTO.setMessage("Failure");
			return ResponseEntity.status(HttpStatus.CONFLICT).body(failureDTO);
		}
	}
	
	public ResponseEntity<Object> deleteEmployee(String userID){
		Optional<Employee> empFound = repository.findByUserID(userID);
		ResponseFailureDTO failureDTO = new ResponseFailureDTO();
		UpdateResponseDTO updateDTO = new UpdateResponseDTO();
		EmployeeResponseFailureDTO responseFailureDTO = new EmployeeResponseFailureDTO();
		EmployeeUpdateResponseDTO updateResponseDTO = new EmployeeUpdateResponseDTO();
		
		if(empFound.isPresent()) {
			Employee employee = empFound.get();
			if(employee.getDelFlg() != 'Y') {
				employee.setDelFlg('Y');
				employee.setModifiedAt(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
				
				repository.save(employee);
				
				updateResponseDTO.setStatusCode(HttpStatus.OK.value());
				updateResponseDTO.setReason("Employee deleted successful");
				updateDTO.setMessage("Success");
				updateDTO.setResponse(updateResponseDTO);
				return ResponseEntity.status(HttpStatus.OK).body(updateDTO);
			}else {
				responseFailureDTO.setStatusCode(HttpStatus.CONFLICT.value());
				responseFailureDTO.setReason("User id already deleted");
				failureDTO.setResponse(responseFailureDTO);
				failureDTO.setMessage("Failure");
				return ResponseEntity.status(HttpStatus.CONFLICT).body(failureDTO);
			}
		}else {
			responseFailureDTO.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseFailureDTO.setReason("User id not found");
			failureDTO.setResponse(responseFailureDTO);
			failureDTO.setMessage("Failure");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(failureDTO);
		}
	}
}
