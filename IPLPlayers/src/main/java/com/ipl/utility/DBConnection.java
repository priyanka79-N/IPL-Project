package com.ipl.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static String URL="jdbc:mysql://localhost:3306/batch407db";
	private static String USER="root";
	private static  String pass="root"; 
	
	public static Connection getConnection() {
		Connection conn=null;
		
		
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				conn=DriverManager.getConnection(URL,USER,pass);
			} catch (ClassNotFoundException e) {
				
				e.printStackTrace();
			} catch (SQLException e) {
			
				e.printStackTrace();
			}
			
			
		
		return conn;

}}
