package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.loan.Dao.LoanDAO;
import com.loan.model.LoanApplication;
import com.loan.model.User;

/**
 * Servlet implementation class ViewLoanController
 */
@WebServlet("/ViewLoanController")
public class ViewLoanController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		 HttpSession session = request.getSession(false);
	        User user = (User) session.getAttribute("user");

	        if (user == null) {
	            response.sendRedirect("login.jsp");
	            return;
	        }

	        LoanDAO dao = new LoanDAO();
	        List<LoanApplication> loans = dao.getLoansByUser(user.getId());

	        request.setAttribute("loanList", loans);
	        request.getRequestDispatcher("loanStatus.jsp").forward(request, response);

	}

}
