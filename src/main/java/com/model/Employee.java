package com.model;

public class Employee {
	
	private int empId;
	private String name;
	private String email;
	private String mobile;
	private int salary;
	private boolean isActive;
	
	public Employee(int empId, String name, String email, String mobile, int salary,boolean isActive) {
		super();
		this.empId = empId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.salary = salary;
		this.isActive = isActive;
	}
	
	

	public Employee(int empId, String name, String email, String mobile, int salary) {
		super();
		this.empId = empId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.salary = salary;
	}



	public Employee(String name, String email, String mobile, int salary) {
		super();
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.salary = salary;
		
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", salary="
				+ salary + ", isActive=" + isActive + "]";
	}

	
	
	
	
	

}
