<%@ page language="java" import = "com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="text-align: center;">UPDATE EMPLOYEE</h1>

<% Employee emp = (Employee)request.getAttribute("emp"); %>

	<form action="update" method="post">
	
		<input type="hidden" name="empId" placeholder="Employee Id" value="<%= emp.getEmpId() %>">
	
		<label for="name">Name: </label>
		<input type=" text" name="name" placeholder="Enter Name" value="<%= emp.getName() %>">
		
		<label for="email">Mail: </label>
		<input type=" email" name="email" placeholder="Enter mail Id" value="<%= emp.getEmail() %>">
		
		<label for="mobile">Mobile: </label>
		<input type=" number" name="mobile" placeholder="Enter mobile number" value="<%= emp.getMobile() %>">
		
		<label for="salary">Salary: </label>
		<input type=" text" name="salary" placeholder="Enter Salary" value="<%= emp.getSalary() %>">
		
		<label for="isActive">isActive: </label>
		<input type="text" name="isActive" placeholder="isActive..?" value="<%= emp.isActive() %>">
		
		
		<input type="submit" value="Update Employee">
	
	</form>

</body>
</html>