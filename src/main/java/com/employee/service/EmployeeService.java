package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dao.EmployeeDao;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;

@Service
public class EmployeeService
{
	@Autowired
	EmployeeDao dao;
	
	
	public void employeeRegistration(EmployeeDetailsDTO detailsDTO)
	{
		EmployeeDetails employeeDetails = new EmployeeDetails();
		employeeDetails.setName(detailsDTO.getName());
		employeeDetails.setEmail(detailsDTO.getEmail());
		employeeDetails.setDeptno(detailsDTO.getDeptno());
		employeeDetails.setMobile(detailsDTO.getMobile());
		employeeDetails.setGender(detailsDTO.getGender());
		employeeDetails.setSalary(detailsDTO.getSalary());
		employeeDetails.setAddress(detailsDTO.getAddress());
		
		dao.insertEmployeeDetails(employeeDetails);
	}
	
	//GET ALL EMPLOYEES DATA
		public List<EmployeeDetails> getAllEmployeeData()
		{
			 List<EmployeeDetails> allEmployeeData = dao.getAllEmployeeData();
			 if (allEmployeeData.isEmpty()) 
			 {
				 return null;
			}else {
				return allEmployeeData;
			}
		}
		//DELETE  EMPLOYEE DETAILS BY USING ID
		public void deleteById(int empid)
		{
			 dao.deleteById(empid);
		}
		
	public EmployeeDetails getById(int empid)
	{
		return dao.getEmpById(empid);
	}
	
	
	public EmployeeDetails updateEmployee(EmployeeDetails details)
	{
		return dao.updateEmpDetailes(details);
	}
	
	public List<EmployeeDetails> getFilteredData(String filterdata)
	{
		 List<EmployeeDetails> filteredData = dao.getFilteredData(filterdata);
		 if(!filteredData.isEmpty())
			 return filteredData;
		 else
			 return null;
	}
	
}
