package com.pruthvi.demo.exception;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class GlobalExceptionHnadler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<ErrorResponse> handleInvalidInputException(Exception expObj) {

		/** add structure to error to look good , you can directly throw your Exception **/
		var error = new Error("ERROR_INVALID", expObj.getMessage(),"");
		var errorDataItem = new ErrorResponseDataItems();
		errorDataItem.setErrors(new ArrayList<>(List.of(error)));
		ArrayList<ErrorResponseDataItems> dataItems = new ArrayList<>();
		dataItems.add(errorDataItem);
		var errorReponse = new ErrorResponse("Error", OffsetDateTime.now(), "Invalid Input Exception", dataItems);
		return new ResponseEntity<ErrorResponse>(errorReponse, HttpStatus.BAD_REQUEST);
	}
	
	@Override
	public ResponseEntity handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        var errorDataItem = new ErrorResponseDataItems();
        var error = new ArrayList<Error>();
        for(var entrySet : errors.entrySet()) {
        	error.add(new Error("ERROR_INVALID",entrySet.getValue(),entrySet.getKey()));
        }
        errorDataItem.setErrors(error);
        ArrayList<ErrorResponseDataItems> dataItems = new ArrayList<>();
		dataItems.add(errorDataItem);
        var errorReponse = new ErrorResponse("Error", OffsetDateTime.now(), "Invalid Input Exception", dataItems);
        return new ResponseEntity<ErrorResponse>(errorReponse, HttpStatus.BAD_REQUEST);
    }
	
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleSecurityException(Exception expObj) {
		/** add structure to error to look good , you can directly throw your Exception **/
		var error = new Error("401_INCORRECT_CREDENTIALS", expObj.getMessage(),"");
		var errorDataItem = new ErrorResponseDataItems();
		errorDataItem.setErrors(new ArrayList<>(List.of(error)));
		ArrayList<ErrorResponseDataItems> dataItems = new ArrayList<>();
		dataItems.add(errorDataItem);
		var errorReponse = new ErrorResponse("Error", OffsetDateTime.now(), "Invalid username or password ", dataItems);
		return new ResponseEntity<ErrorResponse>(errorReponse, HttpStatus.UNAUTHORIZED);
	}

}
