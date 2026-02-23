package com.loan.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	Connection con=null;
	public Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/loanEmi","root","root");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return con;
		
		
	}
}
