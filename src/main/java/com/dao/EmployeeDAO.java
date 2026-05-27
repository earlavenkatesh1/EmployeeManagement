package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;
import com.util.Constants;
import com.util.DbConnection;

public class EmployeeDAO {

	public List<Employee> getEmployee()
	{
		List<Employee> empList = new ArrayList<Employee>();
		try
		{
			Connection con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.SELECT_EMPLOYESS);
			ResultSet rs = statement.executeQuery();
			
			
			while(rs.next())
			{
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String mobile = rs.getString(4);
				int salary = rs.getInt(5);
				boolean isActive = rs.getBoolean(6);
				
				Employee emp = new Employee(id, name, email, mobile, salary, isActive);
				empList.add(emp);
				
			}
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return empList;
	}
	
	public void saveEmployee(Employee emp)
	{
		try
		{
			Connection con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.INSERT_EMPLOYEE);
			
			statement.setString(1, emp.getName());
			statement.setString(2, emp.getEmail());
			statement.setString(3, emp.getMobile());
			statement.setInt(4, emp.getSalary());
			
			statement.executeUpdate();
		}
		catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
	
	public void deleteEmp(int empId)
	{
		try {
			Connection con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.DELETE_EMPLOYEE);
			
			statement.setBoolean(1, false);
			statement.setInt(2, empId);
			
			statement.executeUpdate();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public Employee getEmployeeById(int empId)
	{
		Employee emp=null;
		try {
			Connection con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.SELECT_EMP_BY_ID);
			statement.setInt(1, empId);
			ResultSet rs = statement.executeQuery();
			
			while(rs.next())
			{
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String mobile = rs.getString(4);
				int salary = rs.getInt(5);
				boolean isActive = rs.getBoolean(6);
				
				emp = new Employee(id, name, email, mobile, salary, isActive);
				
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return emp;
	}
	
	public void updateEmployee(Employee emp) 
	{
		try {
			Connection connection = DbConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_EMP);
			statement.setString(1, emp.getName());
			statement.setString(2, emp.getEmail());
			statement.setString(3, emp.getMobile());
			statement.setInt(4, emp.getSalary());
			statement.setInt(5, emp.getEmpId());
			
			statement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
