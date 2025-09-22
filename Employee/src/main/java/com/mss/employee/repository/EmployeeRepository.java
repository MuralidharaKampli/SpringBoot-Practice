package com.mss.employee.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String>{
	Optional<Employee> findByEmployeeID(Integer employeeID);

	Optional<Employee> findByEmailID(String emailID);

	Optional<Employee> findByPhone(Long phone);

	Optional<Employee> findByUserID(String userID);
}
