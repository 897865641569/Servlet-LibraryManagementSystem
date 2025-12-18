package com.dao;

import java.util.List;

import com.model.Employee;
import com.util.DBUtility;
import java.sql.PreparedStatement;
import  java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EmployeeDAOImpl implements EmployeeDAO{

	@Override
	public int saveEmployee(Employee employee) {
		int noOfRows=0;
		String sql="insert into employee values(?,?,?,?)";
		try(Connection con=DBUtility.getInstance().getDBConnection();PreparedStatement ps=con.prepareStatement(sql)){
		   ps.setInt(1, employee.getUniqId());
		   ps.setString(2, employee.getName());
		   ps.setString(3, employee.getDept());
		   ps.setDouble(4, employee.getSalary());
		   
		   noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			 System.out.println("saveEmployee"+e);
		}
		return noOfRows;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee>list=new ArrayList<Employee>();
		Employee employee=null;
		String sql="select * from employee";
		try(Connection con=DBUtility.getInstance().getDBConnection();PreparedStatement ps = con.prepareStatement(sql)){
		  ResultSet rs =ps.executeQuery();
		  while(rs.next()) {
			employee = new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
			list.add(employee);
		  }
		}catch(Exception e) {
			  System.out.println("getAllEmployee"+e);
		  }
		
		return  list;
	}

	@Override
	public int updateEmployee(Employee employee) {
		int noOfRows=0;
		String sql="update employee  set Name=?,dept=?,Salary=? where UniqId=?";
		try(Connection con=DBUtility.getInstance().getDBConnection();PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, employee.getName());
			ps.setString(2, employee.getDept());
			ps.setDouble(3, employee.getSalary());
			ps.setInt(4, employee.getUniqId());
			noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			System.out.println("updateEmployee"+e);
		}
				return noOfRows;
	}

	@Override
	public Employee findEmployeeById(int UniqId) {
		Employee employee = null;
		String sql="select * from employee where UniqId=?";
		try(Connection con=DBUtility.getInstance().getDBConnection();PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, UniqId);
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
				employee = new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
				
			}
			
		}catch(Exception e) {
			System.out.println("FindEmployeeByID"+e);
		}
		return employee;
	}

	@Override
	public int deleteEmployee(int UniqId) {
		int noOfRows=0;
		String sql = "delete from employee where UniqId=?";

		try(Connection con=DBUtility.getInstance().getDBConnection();PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1, UniqId);
			noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			System.out.println("deleteStudent"+e);
		}
		return noOfRows;
	}

}
