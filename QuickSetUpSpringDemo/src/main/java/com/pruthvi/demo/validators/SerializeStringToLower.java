package com.pruthvi.demo.validators;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = { SerializetoLowerCase.class })
public @interface SerializeStringToLower {
	String message() default "Field must be lowercase";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

}
