package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTablePrep {

	public static void main(String[] args) 
	{
		String url ="jdbc:mysql://localhost:3306/javadb";
		String username = "root";
		String password = "admin";
		String sqlquery = 
				"""
				create table student(studentName varchar(20), 
				studID int primary key,
				city varchar(20))
				""";
		try (Connection connection = DriverManager.getConnection(url,username,password);
		Statement statement = connection.prepareStatement(sqlquery);)
		{
			boolean status = statement.execute(sqlquery);
			System.out.println("Table created "+ !status);
		}
		catch(SQLException e)
		{
		System.out.println(e.getMessage());
		}
		
		
		

	}

}
