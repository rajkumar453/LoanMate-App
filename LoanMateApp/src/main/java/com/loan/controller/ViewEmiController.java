package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.loan.Dao.EmiDAO;
import com.loan.model.Emi;
import com.loan.model.EmiSchedule;

/**
 * Servlet implementation class ViewEmiController
 */
@WebServlet("/ViewEmiController")
public class ViewEmiController extends HttpServlet {
//	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int loanId=Integer.parseInt(request.getParameter("loanId"));
		EmiDAO dao=new EmiDAO();
		 List<Emi> emiList = dao.getEmisByLoanId(loanId);
//		List<EmiSchedule> emilist=dao.getEmiByLoan(loanId);
		request.setAttribute("emiList", emiList);
		request.getRequestDispatcher("viewEmi.jsp").forward(request, response);
	}

}
