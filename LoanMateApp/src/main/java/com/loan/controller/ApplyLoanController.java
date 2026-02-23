package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.loan.Dao.LoanDAO;
import com.loan.model.LoanApplication;
import com.loan.model.User;

/**
 * Servlet implementation class ApplyLoanController
 */
@WebServlet("/ApplyLoanController")
public class ApplyLoanController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		User user = (User) session.getAttribute("user");
		if (user == null) {
			response.sendRedirect("login.jsp");
			return;
		}
		String loanType = request.getParameter("loanType");
		double amount = Double.parseDouble(request.getParameter("amount"));
		int tenure = Integer.parseInt(request.getParameter("tenure"));

		LoanApplication loan = new LoanApplication();
		loan.setUserId(user.getId());
		loan.setLoanType(loanType);
		loan.setAmount(amount);
		loan.setTenure(tenure);
		loan.setStatus("PENDING");
		LoanDAO dao = new LoanDAO();
		String success = dao.applyLoan(loan);

		if (success.equals("success")) {
			response.sendRedirect("loanStatus.jsp");
			System.out.println("Loan Applied Successfully");
		} else {
			response.sendRedirect("applyLoan.jsp");
			System.out.println("Loan Application failed");
		}
	}

}
