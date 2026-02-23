package com.loan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.loan.model.User;
import com.loan.utility.DbConnection;

public class UserDao implements UserDaoInterface {

	Connection con=null;
	String status="fail";
	@Override
	public String registerUser(User user) {
		try {
			DbConnection dbc=new DbConnection();
			con=dbc.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into users(name,email,password,role) values(?,?,?,?)");
			ps.setString(1, user.getName());
			ps.setString(2,user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			
			
			int n=ps.executeUpdate();
			if(n>0) {
				status="success";
			}
		}catch(Exception e) {
			System.out.println(e);
		}
			return status;
		}
	@Override
	public User login(String email, String password) {
		User l = null;
		try {
			DbConnection dbc=new DbConnection();
			con=dbc.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from users where email=? and password =?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				  l = new User();
				l.setId(rs.getInt("id"));
				l.setName(rs.getString("name"));
				l.setEmail(rs.getString("email"));
				l.setRole(rs.getString("role"));
			}
			}catch(Exception e){
				System.out.println(e);
			}
		return l;
	}

	
	
}
