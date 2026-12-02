package com.prep.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class InsertDemo 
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
		
		try (Connection connection = DriverManager.getConnection(url,username,password);
		Statement statement = connection.createStatement();
				Scanner scr = new Scanner(System.in);)
		{
			for(int i =0;i<5;i++)
			{
				System.out.println("Enter name");
				String name = scr.nextLine();
				
				System.out.println("Enter ID");
				int id = scr.nextInt();
				
				System.out.println("Enter city");
				String city = scr.next();
				
				String sql = "insert into employee values('"+name+"',"+id+",'"+city+"')";
				statement.execute(sql);
			}
		}
		catch(SQLException e)
		{
		System.out.println(e.getMessage());
		}
		
	}

}
