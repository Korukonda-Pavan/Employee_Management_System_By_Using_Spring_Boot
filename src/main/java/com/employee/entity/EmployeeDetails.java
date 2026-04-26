package com.employee.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee_details")
public class EmployeeDetails 
{
	@Id
	@Column(name = "emp_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empid;
	@Column(name = "emp_name", nullable = false)
	private String name;
	@Column(name = "emp_email",unique = true, nullable = false)
	private String email;
	@Column(name = "emp_mobile",unique = true, nullable = false)
	private Long mobile;
	@Column(name = "emp_salary", nullable = false)
	private Double salary;
	@Column(name = "emp_deptno", nullable = false)
	private int deptno;
	@Column(name = "emp_gender",nullable = false)
	private String gender;
	@Column(name = "emp_addres", nullable = false)
	private String address;
	
	
}
