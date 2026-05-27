package com.controller;

import java.io.IOException;

import com.dao.EmployeeDAO;
import com.model.Employee;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/update")
public class UpdateEmployeeServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int empId = Integer.parseInt(req.getParameter("id"));
		EmployeeDAO employeeDAO = new EmployeeDAO();
		Employee employee = employeeDAO.getEmployeeById(empId);
		
		req.setAttribute("emp", employee);
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("updateEmployee.jsp");
		requestDispatcher.forward(req, resp);
		
		
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int empId = Integer.parseInt(req.getParameter("empId"));
		String name = req.getParameter("name");
		String mail = req.getParameter("email");
		String mobile = req.getParameter("mobile");
		int salary = Integer.parseInt(req.getParameter("salary"));
		
		Employee emp = new Employee(empId,name, mail, mobile, salary);
		
		EmployeeDAO employeeDAO = new EmployeeDAO();
		employeeDAO.updateEmployee(emp);
		
		resp.sendRedirect("employees");
		
	}
}
