package com.eazydeals.helper;

import java.sql.Connection;
import java.sql.DriverManager;


public class ConnectionProvider{
	
	private static final long serialVersionUID = 1L;
	private static Connection connection;

	public static Connection getConnection() {
		try {
			// Load MySQL driver explicitly (optional for JDBC 4+)
			Class.forName("com.mysql.cj.jdbc.Driver");

			if (connection == null || connection.isClosed()) {
				// Assign to the class-level variable, not a local variable!
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/eazydeals","root","root");


				if (connection != null) {
					System.out.println("Connection Provider established connection");
				} else {
					System.out.println("Failed to establish connection");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return connection;
	}
}


