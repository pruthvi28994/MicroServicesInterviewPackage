package com.pruthvi.demo.dto;
import com.pruthvi.demo.validators.SerializeStringToLower;
import com.pruthvi.demo.validators.UniqueEmailValidator;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterDetails {
	
	@NotBlank(message = "First Name Cannot Be Blank")
	private String firstName;
	
	@NotBlank(message = "Last Name cannot Be Blank")
	private String lastName;
	
	@NotBlank(message = "Email Id is Required")
	@Email
	@UniqueEmailValidator     //Custom Validator
	@SerializeStringToLower
	private String email;
	
	@NotBlank(message = "Password cannot be Blank")
	@Min(value = 6,message = "Password should be of mininum 6 Characters")
	private String password;
	
	private String roles= "USER";
}
