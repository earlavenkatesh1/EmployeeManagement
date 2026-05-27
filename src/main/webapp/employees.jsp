<%@ page language="java" import = "java.util.*,com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<marquee>Hi <%= session.getAttribute("username")  %> Welcome to Employee Management mini project</marquee>
	<h1 style="text-align: center;">Employees Page</h1>
	<br>
	
	<a href="addEmployee.jsp">Add Employee</a>
	<br>
	
	<br>
	
	<table border="1">
	
		<tr>
			<th>Employee Id </th>
			<th> Name </th>
			<th>Mail </th>
			<th>Mobile </th>
			<th>Salary </th>
			<th>isActive</th>
			<th>Actions</th>
		</tr>
		
		<% List<Employee> employeeList =  (List<Employee>) request.getAttribute("empList"); 
		
			for(Employee emp: employeeList){
		
		%>
		
		<tr>
			<td> <%= emp.getEmpId() %> </td>
			<td> <%= emp.getName() %> </td>
			<td> <%= emp.getEmail() %> </td>
			<td> <%= emp.getMobile() %> </td>
			<td> <%= emp.getSalary() %> </td>
			<td> <%= emp.isActive() %> </td>
			
			<td> <a href="update?id=<%= emp.getEmpId() %>">update Emp</a> || <a href="delete?id=<%= emp.getEmpId() %>">delete Emp</a> </td>
		</tr>
		
		<% } %>
	</table>
</body>
</html>