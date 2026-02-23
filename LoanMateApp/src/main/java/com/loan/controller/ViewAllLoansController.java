package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.loan.Dao.LoanDAO;
import com.loan.model.LoanApplication;
import com.loan.model.User;

/**
 * Servlet implementation class ViewAllLoansController
 */
@WebServlet("/ViewAllLoansController")
public class ViewAllLoansController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		User admin = (User) request.getSession().getAttribute("user");
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }
		  LoanDAO dao = new LoanDAO();
	        List<LoanApplication> loanList = dao.getAllLoans();

	        request.setAttribute("loanList", loanList);
	        request.getRequestDispatcher("adminLoans.jsp").forward(request, response);
	}

}
