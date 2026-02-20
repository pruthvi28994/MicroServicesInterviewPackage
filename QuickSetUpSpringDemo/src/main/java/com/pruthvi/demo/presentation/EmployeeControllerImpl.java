package com.pruthvi.demo.presentation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruthvi.demo.dto.EmployeeDetail;
import com.pruthvi.demo.dto.EmployeeResponse;
import com.pruthvi.demo.exception.InvalidInputException;
import com.pruthvi.demo.service.EmployeeService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/employee/v1")
@Tag(name = "Employee Controller", description = "Operations related to employees")
public class EmployeeControllerImpl implements EmployeeController{

	private EmployeeService employeeService;
	
	public EmployeeControllerImpl(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	@Override
	public ResponseEntity<EmployeeResponse> getEmployeeDetails(Long employeeId) throws InvalidInputException {
		return new ResponseEntity<EmployeeResponse>(employeeService.getEmployeeDetails(employeeId), HttpStatus.OK) ;
	}

	@Override
	public ResponseEntity<EmployeeResponse> saveEmployeeDetails(EmployeeDetail employeeDetail) throws InvalidInputException {
		return new ResponseEntity<EmployeeResponse>(employeeService.saveEmployeeDetails(employeeDetail), HttpStatus.ACCEPTED);
	}

	@Override
	public ResponseEntity<EmployeeResponse> deleteEmployee(Long employeeId) throws InvalidInputException {
		// TODO Auto-generated method stub
		return new ResponseEntity<EmployeeResponse>(employeeService.deleteEmployee(employeeId), HttpStatus.ACCEPTED);
	}

}
