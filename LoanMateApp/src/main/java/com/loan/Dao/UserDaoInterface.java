package com.loan.Dao;

import com.loan.model.User;

public interface UserDaoInterface {

	 public String registerUser(User user);
	 public User login(String email, String password);
}