package com.employee.dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.employee.controller.EmployeeController;
import com.employee.entity.EmployeeDetails;
import com.employee.repository.EmployeeRepository;

@Repository
public class EmployeeDao
{

	@Autowired
	EmployeeRepository employeeRepository;

	
	//INSERTION OF EMPLOYEE DETAILS
	public EmployeeDetails insertEmployeeDetails(EmployeeDetails employeeDetails)
	{
		return employeeRepository.save(employeeDetails);
	}
	
	//GET ALL EMPLOYEES DATA
	public List<EmployeeDetails> getAllEmployeeData()
	{
		return employeeRepository.findAll();
	}
	
	// DELETE EMPLOYEE DETAILS BY USING ID
	public void deleteById(int empid) 
	{
		 employeeRepository.deleteById(empid);
	}
	// GET EMPLOYEE DETAILS BY USING ID
	public EmployeeDetails getEmpById(int empid) 
	{
		return employeeRepository.findById(empid).get();
	}
	
	public EmployeeDetails updateEmpDetailes(EmployeeDetails details)
	{
		 return employeeRepository.save(details);
	}
	
	
	public  List<EmployeeDetails> getFilteredData(String filterdata)
	{
		return employeeRepository.findByNameOrEmailOrGenderOrAddress(filterdata, filterdata, filterdata, filterdata);
	}
	
	
	
	
//	@Modifying -> other than the selection we are creating the JPQL query
//	@Transactional -> for perminant changes in table
	
	
}
