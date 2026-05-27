package com.util;

public class Constants {
	
	public static final String USERNAME = "root";
	public static final String PASSWORD = "root";
	public static final String URL = "jdbc:mysql://localhost:3306/webapps";
	
	public static final String INSERT_ADMIN = "insert into admins (username,password) values(?,?)";
	public static final String SELECT_ADMIN = "select * from admins where username = ? and password = ?";
	public static final String SELECT_EMPLOYESS = "Select * from employees";
	public static final String INSERT_EMPLOYEE = "insert into employees (name,email,mobile,salary) values(?,?,?,?)";
	
	public static final String DELETE_EMPLOYEE = "update employees set isActive = ? where empid = ?";
	public static final String SELECT_EMP_BY_ID = "select * from employees where empid = ?";
	public static final String UPDATE_EMP = "update employees set name = ? , email = ?, mobile = ?, salary = ? where empid = ?";
	
	
}
