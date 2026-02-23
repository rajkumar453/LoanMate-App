package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.loan.Dao.UserDao;
import com.loan.model.User;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		User l=new User();
		
		l.setName(name);
		l.setEmail(email);
		l.setPassword(password);
		l.setRole("CUSTOMER");
		
		UserDao dao=new UserDao();
		String success=dao.registerUser(l);
		
		if(success.equals("success")) {
			response.sendRedirect("login.jsp?msg=Registered Successfully");
		}else {
			response.sendRedirect("index.jsp?error=Regstriation failed");
		}
	}

}
