package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.loan.Dao.UserDao;
import com.loan.model.User;

/**
 * Servlet implementation class LoginController
 */
@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		UserDao dao=new UserDao();
		User user=dao.login(email, password);
		
		if(user!=null && user.getId() > 0) {
			HttpSession session=request.getSession(true);
			session.setAttribute("user",user);
			System.out.println("Session user set :"+session.getAttribute("user"));
			
			if("ADMIN".equals(user.getRole())) {
				response.sendRedirect("adminDashboard.jsp");
			}else {
				System.out.println("Customer");
				response.sendRedirect("customerDashboard.jsp");
			}
		} else {
			 request.setAttribute("error", "Invalid email or password");
//			response.sendRedirect("login.jsp?error=Invalid Credentials");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}

}
