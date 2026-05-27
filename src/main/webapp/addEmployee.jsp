<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Add Employee</h1>
	
	<form action="addEmployee" method="post">
	
		<label for="name">Name: </label>
		<input type=" text" name="name" placeholder="Enter Name">
		
		<label for="email">Mail: </label>
		<input type=" email" name="email" placeholder="Enter mail Id">
		
		<label for="mobile">Mobile: </label>
		<input type=" number" name="mobile" placeholder="Enter mobile number">
		
		<label for="salary">Salary: </label>
		<input type=" text" name="salary" placeholder="Enter Salary">
		
		
		<input type="submit" value="Add Employee">
	
	</form>
	
</body>
</html>