package com.dao;
import com.model.Employee;
import java.util.List;

public interface EmployeeDAO {
	
	int saveEmployee(Employee employee);
	List<Employee> getAllEmployee();
	int updateEmployee(Employee employee);
	Employee findEmployeeById(int UniqId);
	int deleteEmployee(int UniqId);
	
	
	

}
