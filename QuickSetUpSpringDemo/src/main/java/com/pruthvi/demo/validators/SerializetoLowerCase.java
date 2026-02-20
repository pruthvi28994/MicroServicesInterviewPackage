package com.pruthvi.demo.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SerializetoLowerCase implements ConstraintValidator<SerializeStringToLower, String> {

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (value == null)
			return true; // allow nulls
		return value.equals(value.toLowerCase());

	}

}
