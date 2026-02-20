package com.pruthvi.demo.validators;

import com.pruthvi.demo.repo.UserDetailsRepo;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UniqueEmailValidation implements ConstraintValidator<UniqueEmailValidator, String> {

	private UserDetailsRepo userRepo;
	
	
	public UniqueEmailValidation(UserDetailsRepo userRepo) {
		super();
		this.userRepo = userRepo;
	}


	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if(userRepo.findByEmail(value).isPresent()) {
			return false;
		}
		return true;
	}

}
