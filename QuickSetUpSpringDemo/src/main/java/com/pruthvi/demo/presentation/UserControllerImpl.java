package com.pruthvi.demo.presentation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruthvi.demo.dto.UserDetailsResponse;
import com.pruthvi.demo.dto.UserRegisterDetails;
import com.pruthvi.demo.entity.UserInfo;
import com.pruthvi.demo.exception.InvalidInputException;
import com.pruthvi.demo.service.UserRegisterService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user-details/v1")
@Tag(name = "User Details Controller", description = "Operations related to User Details")
public class UserControllerImpl implements UserController {

	@Autowired
	UserRegisterService userRegisterService;
	
	@Override
	public ResponseEntity<UserDetailsResponse> saveUserDetails(@Valid UserRegisterDetails userRegisterDetails) throws InvalidInputException {
		return new ResponseEntity<UserDetailsResponse>(userRegisterService.saveUserDetails(userRegisterDetails),HttpStatus.CREATED);
	}

	@Override
	public ResponseEntity<UserDetailsResponse> userLogin(@Valid UserInfo userInfo) throws InvalidInputException {
		return new ResponseEntity<UserDetailsResponse>(userRegisterService.userLogin(userInfo),HttpStatus.ACCEPTED);
	}

}
