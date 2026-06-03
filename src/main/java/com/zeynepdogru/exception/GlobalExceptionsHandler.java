package com.zeynepdogru.exception;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionsHandler {
	
	private List<String> addMapValue( List <String> list, String value) {
		list.add(value);
		return list;
	}
	
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	private ResponseEntity<ApiError> handleNotValidException(MethodArgumentNotValidException exception) {
		
		Map<String, List<String>> map = new HashMap<>();
		
		for (ObjectError obj : exception.getAllErrors()) {
			String fieldname= ((FieldError)obj).getField();
			if(map.containsKey(fieldname)) {
				map.put(fieldname, addMapValue(map.get(fieldname), obj.getDefaultMessage()));	
			}else {
				map.put(fieldname, addMapValue(new ArrayList<>(), obj.getDefaultMessage()));
			}
			
		}
		
		return ResponseEntity.badRequest().body(createApiError(map));
		
	}
 
		private ApiError createApiError(Map<String, List<String>> errors) {
			ApiError apiError= new ApiError();
			
			apiError.setId(UUID.randomUUID().toString());
			apiError.setErrorTime(new Date());
			apiError.setErrors(errors);
			
			return apiError;
}
		
		
		
		
}
