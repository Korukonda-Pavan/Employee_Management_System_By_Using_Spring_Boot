package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetailsDTO 
{

	@NotNull(message = "Name Should Not Be Null")
	@NotBlank(message = "Name should not containes spaces at Starting")
	@Pattern(regexp = "^[A-za-z]+$", message = "Name Should not containe digits")
	private String name;
	@Email(message = "Invalid EmailId")
	private String email;
	@NotNull(message = "mobile Should Not Be Null")
	@Max(value = 9999999999l, message = "invalid Mobile Number")
	@Min(value = 6000000000l, message = "Mobile number should start with 6 or 7or 8 or 9")
	private Long mobile;
	@NotNull(message = "Salary Should Not Be Null")
	@PositiveOrZero(message = "Salary Should Be Zero Or More Than Zero")
	private Double salary;
	@PositiveOrZero(message = "DeptNo Should Be Zero Or More Than Zero")
	private int deptno;
	@NotNull(message = "Gender Should Not Be Null")
	private String gender;
	@NotNull(message = "Address Should Not Be Null")
	private String address;
	
}
