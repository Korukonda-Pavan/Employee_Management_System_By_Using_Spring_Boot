package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/*
@SpringBootApplication is the combination of @SpringBootConfiguration, @EnabeAutoConfiguration, @ComponentScan
* It is used to run the spring boot project
 * It is used to enable auto configuration
 * It is used to Enable Spring Boot Configuration
 * It us used to show the path of the component classes 
 */

@SpringBootApplication
public class EmployeeManagementSystemByUsingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemByUsingSpringBootApplication.class, args);
	}

}
