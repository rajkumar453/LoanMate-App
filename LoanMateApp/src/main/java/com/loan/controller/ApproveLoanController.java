package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.loan.Dao.EmiDAO;
import com.loan.Dao.LoanDAO;
import com.loan.model.LoanApplication;
import com.loan.utility.EmiCalculator;

/**
 * Servlet implementation class ApproveLoanController
 */
@WebServlet("/ApproveLoanController")
public class ApproveLoanController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		int loanId=Integer.parseInt(request.getParameter("loanId"));
		String status=request.getParameter("status");
        double interestRate = Double.parseDouble(request.getParameter("interestRate"));

        LoanDAO loanDao=new LoanDAO();
        String updated = loanDao.updateLoanStatus(loanId, status, interestRate);
        if("APPROVED".equals(status)&& "APPROVED".equals(updated)) {
        	double amount = Double.parseDouble(request.getParameter("amount")); 
            int tenure = Integer.parseInt(request.getParameter("tenure")); 
            LoanApplication loan=loanDao.getLoanById(loanId);
            double emiAmount=EmiCalculator.calculateEmi(
            	loan.getAmount(), loan.getInterestRate(), loan.getTenure());
            EmiDAO emiDAO=new EmiDAO();
            emiDAO.generateEmiSchedule(loanId, emiAmount, loan.getTenure());
        }
        	response.sendRedirect("viewAllLoans.jsp");
        }
	
	}

