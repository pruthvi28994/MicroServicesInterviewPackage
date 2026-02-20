package com.pruthvi.demo.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pruthvi.demo.dto.EmployeeDetail;
import com.pruthvi.demo.dto.EmployeeResponse;
import com.pruthvi.demo.exception.ErrorResponse;
import com.pruthvi.demo.exception.InvalidInputException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@Validated
public interface EmployeeController {

	@Operation(summary = "Fetch Employee Details Based on Employee Id", description = "Get Employee Details", operationId = "getEmployeeDetails", responses = {
			@ApiResponse(responseCode = "200", description = "Employee Details Retrieved Successfully", content = @Content(schema = @Schema(implementation = EmployeeResponse.class))),
			@ApiResponse(responseCode = "400", description = "Unexpected Error", content = @Content(schema = @Schema(implementation = ErrorResponse.class))) })
	@GetMapping(path = "/{employeeId}/employee-details")
	public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable Long employeeId)
			throws InvalidInputException;
	
	@Operation(summary = "Add/Update Employee Details", description = "Save Employee Details", operationId = "saveEmployeeDetails", responses = {
			@ApiResponse(responseCode = "200", description = "Employee Details Saved Successfully", content = @Content(schema = @Schema(implementation = EmployeeResponse.class))),
			@ApiResponse(responseCode = "400", description = "Unexpected Error", content = @Content(schema = @Schema(implementation = ErrorResponse.class))) })
	@PutMapping(path = "/save-employee", consumes = "application/json")
	public ResponseEntity<EmployeeResponse> saveEmployeeDetails(@Valid @RequestBody EmployeeDetail employeeDetail)
			throws InvalidInputException;

	@Operation(summary = "Delete Employee Details", description = "Delete Employee Details", operationId = "deleteEmployee", responses = {
			@ApiResponse(responseCode = "200", description = "Employee Details Deleted Successfully", content = @Content(schema = @Schema(implementation = EmployeeResponse.class))),
			@ApiResponse(responseCode = "400", description = "Unexpected Error", content = @Content(schema = @Schema(implementation = ErrorResponse.class))) })
	@DeleteMapping(path = "/{employeeId}/delete-employee")
	public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable Long employeeId) throws InvalidInputException;
}
