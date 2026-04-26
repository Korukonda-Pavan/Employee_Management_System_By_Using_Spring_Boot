package com.employee.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class EmployeeExceptionHandler 
{

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public String methodArgNotNullExcep(MethodArgumentNotValidException validException, Model model) 
	{
		
		Map<String, String> map = new HashMap<>();
		validException.getBindingResult().getFieldErrors().forEach(errors->{
			map.put(errors.getField(), errors.getDefaultMessage());
		});
		 model.addAttribute("invalidmsg", map);
		 return "forward:/regPage";
	}
	
	@ResponseBody
	@ExceptionHandler(NoSuchElementException.class)
	public String noSuchElementException(NoSuchElementException exception, Model model)
	{
		return "No Data Found";
	}
	
	
}
