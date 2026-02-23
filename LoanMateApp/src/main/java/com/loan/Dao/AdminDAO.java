package com.loan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.loan.model.PaymentRecord;
import com.loan.utility.DbConnection;

public class AdminDAO {
	Connection con = null;
	String status = "fail";

	public List<PaymentRecord> getAllPayments() {
        List<PaymentRecord> list = new ArrayList<>();
        try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con
					.prepareStatement("SELECT e.emi_id, e.loan_id, u.id AS user_id, u.name AS user_name,e.emi_amount, e.due_date, e.payment_date, e.status "+"FROM emi_schedule e " +"JOIN loan_applications l ON e.loan_id = l.id "+"JOIN users u ON l.user_id = u.id"+ "ORDER BY e.due_date");
			ResultSet rs=ps.executeQuery();
			  while (rs.next()) {
	                PaymentRecord p = new PaymentRecord();
	                p.setEmiId(rs.getInt("emi_id"));
	                p.setLoanId(rs.getInt("loan_id"));
	                p.setUserId(rs.getInt("user_id"));
	                p.setUserName(rs.getString("user_name"));
	                p.setEmiAmount(rs.getDouble("emi_amount"));
	                p.setDueDate(rs.getDate("due_date"));
	                p.setPaymentDate(rs.getDate("payment_date"));
	                p.setStatus(rs.getString("status"));
	                list.add(p);
	            }	
}
        catch(Exception e) {
        	System.out.println(e);
        }
        return list;
	}
}
