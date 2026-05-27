package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnection {
	
	static Connection con;
	
	public static Connection getConnection() throws SQLException
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			if(con==null)
				con = DriverManager.getConnection(Constants.URL, Constants.USERNAME, Constants.PASSWORD);
			return con;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public Statement statementExecution()
	{
		try
		{
			Connection conn = getConnection();
			return conn.createStatement();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
