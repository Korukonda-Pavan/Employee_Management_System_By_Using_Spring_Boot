package com.employee.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.entity.EmployeeDetails;
import java.util.List;


public interface EmployeeRepository extends JpaRepository<EmployeeDetails, Integer> 
{
		// there is manadatory key for deletion method i.e., removeBy and deleteBy
		// there is No-manadatory key for updation
		// for selection keys are findby, getby, searchby, queryby, streamby etc.,
	
	
	List<EmployeeDetails> findByNameOrEmailOrGenderOrAddress(String name,String email, String gender, String address);
	
}
