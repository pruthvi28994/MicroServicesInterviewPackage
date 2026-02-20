package com.pruthvi.demo.constant;

import java.time.LocalDateTime;

public enum MailServiceConstants {
	
	LOGIN("User Login","Logged In Successfully @ "+LocalDateTime.now()),
	LOGOUT("User Logout","Logged out Successfully"),
	REGISTER("User Registration", "User Details Registered Successfully");

    private final String code;
    private final String message;

    MailServiceConstants(String code, String message) {
		this.code = code;
		this.message=message;		
	}
    
	public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}
