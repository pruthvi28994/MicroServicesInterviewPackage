package com.pruthvi.demo.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pruthvi.demo.dto.UserDetailsResponse;
import com.pruthvi.demo.dto.UserRegisterDetails;
import com.pruthvi.demo.entity.UserInfo;
import com.pruthvi.demo.exception.ErrorResponse;
import com.pruthvi.demo.exception.InvalidInputException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

public interface UserController {
	
	@Operation(summary = "Add/Update User Details", description = "Save User Details", operationId = "saveUserDetails", responses = {
			@ApiResponse(responseCode = "200", description = "Register User Details", content = @Content(schema = @Schema(implementation = UserDetailsResponse.class))),
			@ApiResponse(responseCode = "400", description = "Unexpected Error", content = @Content(schema = @Schema(implementation = ErrorResponse.class))) })
	@PutMapping(path = "/register-user", consumes = "application/json")
	public ResponseEntity<UserDetailsResponse> saveUserDetails(@Valid @RequestBody UserRegisterDetails userRegisterDetails)
			throws InvalidInputException;
	
	@Operation(summary = "Login User Details", description = "Login User Details", operationId = "userLogin", responses = {
			@ApiResponse(responseCode = "200", description = "User Login", content = @Content(schema = @Schema(implementation = UserDetailsResponse.class))),
			@ApiResponse(responseCode = "400", description = "Unexpected Error", content = @Content(schema = @Schema(implementation = ErrorResponse.class))) })
	@PutMapping(path = "/login", consumes = "application/json")
	public ResponseEntity<UserDetailsResponse> userLogin(@Valid @RequestBody UserInfo userInfo)
			throws InvalidInputException;
}
