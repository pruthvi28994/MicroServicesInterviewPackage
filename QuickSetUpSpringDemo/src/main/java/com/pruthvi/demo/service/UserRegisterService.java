package com.pruthvi.demo.service;

import java.time.LocalDateTime;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pruthvi.demo.constant.MailServiceConstants;
import com.pruthvi.demo.dto.UserDetailsResponse;
import com.pruthvi.demo.dto.UserRegisterDetails;
import com.pruthvi.demo.entity.UserInfo;
import com.pruthvi.demo.mapper.EntityEmployeeMapper;
import com.pruthvi.demo.repo.UserDetailsRepo;
import com.pruthvi.demo.securityservice.JwtService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserRegisterService {

	final JwtService jwtService;

	final AuthenticationManager authManager;

	final PasswordEncoder encoder;

	final UserDetailsRepo usersRepo;

	final EntityEmployeeMapper mapper;

	final MailSenderService mailService;

	public UserDetailsResponse saveUserDetails(@Valid UserRegisterDetails userRegisterDetails) {
		var response = new UserDetailsResponse();
		var userInfo = mapper.mapUserRegisterDetailsToUserInfo(userRegisterDetails);
		userInfo.setPassword(encoder.encode(userInfo.getPassword()));
		var userDetails = usersRepo.save(userInfo);
		mailService.sendEmail(userInfo.getEmail(), MailServiceConstants.REGISTER.getCode(),
				MailServiceConstants.REGISTER.getMessage());
		response.setToken(jwtService.generateToken(userInfo));
		response.setTimeStamp(LocalDateTime.now());
		response.setUserInfo(userDetails);
		response.setMessage("User Details Saved Successfully");
		response.setStatus("Success");
		return response;
	}

	public @Nullable UserDetailsResponse userLogin(@Valid UserInfo userInfo) {
		var response = new UserDetailsResponse();
		authManager.authenticate(new UsernamePasswordAuthenticationToken(userInfo.getEmail(), userInfo.getPassword()));
		mailService.sendEmail(userInfo.getEmail(), MailServiceConstants.LOGIN.getCode(),
				MailServiceConstants.LOGIN.getMessage());
		var userDetail = usersRepo.findByEmail(userInfo.getEmail());
		response.setToken(jwtService.generateToken(userDetail.get()));
		response.setTimeStamp(LocalDateTime.now());
		response.setUserInfo(userDetail.get());
		response.setMessage("User Logged Successfully");
		response.setStatus("Success");
		return response;
	}
}
