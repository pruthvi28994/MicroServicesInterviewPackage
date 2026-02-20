package com.pruthvi.demo.dto;

import java.time.LocalDateTime;

import com.pruthvi.demo.entity.UserInfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailsResponse {
	
	private String status;

	private String message;
	
	private LocalDateTime timeStamp;
	
	private UserInfo userInfo;

	private String token;
}
