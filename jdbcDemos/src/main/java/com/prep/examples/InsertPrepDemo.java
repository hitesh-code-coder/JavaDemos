package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class InsertPrepDemo 
{

	public static void main(String[] args) 
	{
		String url ="jdbc:mysql://localhost:3306/javadb";
		String username = "root";
		String password = "admin";
		
	/*	String sqlquery = 
				"""
				create table student(studentName varchar(20), 
				studID int primary key,
				city varchar(20))
				""";*/
		
		String sql = "insert into student values(?,?,?)";

		
		try (Connection connection = DriverManager.getConnection(url,username,password);
		PreparedStatement statement = connection.prepareStatement(sql);
				Scanner scr = new Scanner(System.in);)
		{
			for(int i =0;i<5;i++)
			{
				System.out.println("Enter name");
				String name = scr.next();
				
				System.out.println("Enter ID");
				int id = scr.nextInt();
				
				System.out.println("Enter city");
				String city = scr.next();
				
				statement.setString(1, name);
				statement.setInt(2, id);
				statement.setString(3, city);
				
				//String sql = "insert into employee values('"+name+"',"+id+",'"+city+"')";
				statement.execute();
			}
		}
		catch(SQLException e)
		{
		System.out.println(e.getMessage());
		}
		
	}

}
