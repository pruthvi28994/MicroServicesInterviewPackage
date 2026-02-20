package com.pruthvi.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDetail {
		
	private Long employeeId;

	@NotNull(message ="Enter Employee Name")
	private String name;
	
	@NotNull(message ="Enter the Phone Number")
	private Long phone;
	
	@Override
	public String toString() {
		return "EmployeeDetail [employeeId=" + employeeId + ", name=" + name + ", phone=" + phone + "]";
	}
}
