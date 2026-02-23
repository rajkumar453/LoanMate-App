package com.loan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.loan.Dao.AdminDAO;
import com.loan.model.PaymentRecord;


@WebServlet("/AdminPaymentController")
public class AdminPaymentController extends HttpServlet {
//	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AdminDAO adminDAO=new AdminDAO();
		
		List<PaymentRecord> paymentList=adminDAO.getAllPayments();
		request.setAttribute("paymentList", paymentList);
		request.getRequestDispatcher("adminPayments.jsp").forward(request, response);
	}

}
