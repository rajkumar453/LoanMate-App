package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.loan.Dao.EmiDAO;

/**
 * Servlet implementation class PayEmiController
 */
@WebServlet("/PayEmiController")
public class PayEmiController extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int emiId = Integer.parseInt(request.getParameter("emiId"));
		int loanId = Integer.parseInt(request.getParameter("loanId"));
		 EmiDAO dao = new EmiDAO();
	        dao.payEmi(emiId);
	        dao.markEmiAsPaid(emiId);

	        response.sendRedirect("viewEmi?loanId="+loanId);
	}

}
