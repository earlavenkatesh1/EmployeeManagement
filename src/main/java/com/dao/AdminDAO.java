package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.Admin;
import com.util.Constants;
import com.util.DbConnection;

public class AdminDAO {

	Connection con;
	public void saveAdmin(Admin a)
	{
		
		
		try {
			con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.INSERT_ADMIN);
			statement.setString(1, a.getUserName());
			statement.setString(2, a.getPassword());
			
			statement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean validateAdmin(Admin a)
	{
		
		try {
			con = DbConnection.getConnection();
			PreparedStatement statement = con.prepareStatement(Constants.SELECT_ADMIN);
			statement.setString(1, a.getUserName());
			statement.setString(2, a.getPassword());
			
			ResultSet rs = statement.executeQuery();
			return rs.next();
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
}
