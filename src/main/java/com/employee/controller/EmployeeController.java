package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;
import com.employee.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController 
{
	@Autowired
	EmployeeService employeeService;

	@RequestMapping("/")	
	public String indexPage()
	{
		return "index";
	}
	@RequestMapping("/regPage")	
	public String employeeRegistration(Model model)
	{
		model.addAttribute("empdto", new EmployeeDetailsDTO());
		return "EmployeeRegistration";
	}
	
	// Registration Data
	@RequestMapping("/registration")
	@ResponseBody
	public String employeeDetailsData(@Valid EmployeeDetailsDTO detailsDTO)
	{
		employeeService.employeeRegistration(detailsDTO);
		return "Registered Successfully...";
	}
	
	@RequestMapping("/getDataPage")
	public String displayEmployeeDetailsPage(Model model)
	{
		List<EmployeeDetails> allEmployeeData = employeeService.getAllEmployeeData();
		model.addAttribute("AllEmployeeData", allEmployeeData);
		return "EmployeeData";
	}

	@RequestMapping("/deleteById")
	public String deleteEmployeeById(int empid)
	{
		employeeService.deleteById(empid);
		return "redirect:/getDataPage";
	}
	
	@RequestMapping("/updateById")
	public String getEmployeeById(int empid, Model model)
	{
		EmployeeDetails byId = employeeService.getById(empid);
		model.addAttribute("empdto", byId);
		return "updationEmployeeDetails";
	}
	
	@PostMapping("/updateEmployee")
	public String saveUpdatedEmployee(@ModelAttribute("empdto") EmployeeDetails empdtls) 
	{
	    employeeService.updateEmployee(empdtls);
	    return "redirect:/getDataPage";
	}

	@PostMapping("/filterby")
	public String filterData(String filterdata, Model model)
	{
		List<EmployeeDetails> filteredData = employeeService.getFilteredData(filterdata);
		model.addAttribute("AllEmployeeData", filteredData);
		return "EmployeeData";
	}
	
	
	
	
	
}
