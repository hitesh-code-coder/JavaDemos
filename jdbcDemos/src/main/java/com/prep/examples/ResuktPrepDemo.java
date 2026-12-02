package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
public class ResuktPrepDemo 
{

	public static void main(String[] args) 
	{
		String url ="jdbc:mysql://localhost:3306/javadb";
		String username = "root";
		String password = "admin";
        ArrayList<Employee> empList = new ArrayList<>();

		
		
		String sql = "select * from employee";

		
		try (Connection connection = DriverManager.getConnection(url,username,password);
		PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet rs = statement.executeQuery())
		{
			 while (rs.next()) {

	                Employee emp = new Employee(
	                    rs.getString("empname"),
	                    rs.getInt("empID"),
	                    rs.getString("city")
	                );

	                empList.add(emp);
	            }			 
			 	empList.forEach(System.out::println);
		}
		
		catch(SQLException e)
		{
		System.out.println(e.getMessage());
		}
		
	}

}
