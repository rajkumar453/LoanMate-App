package com.loan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.loan.model.Emi;
import com.loan.model.EmiSchedule;
import com.loan.utility.DbConnection;

public class EmiDAO implements EmiDAOInterface{
	Connection con = null;
	String status = "fail";

	public void generateEmiSchedule(int loanId, double emiAmount, int tenure) {
		try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO emi_schedule(loan_id, emi_amount, due_date, status) VALUES (?, ?, ?, 'PENDING')");

			Calendar cal = Calendar.getInstance();

			for (int i = 1; i <= tenure; i++) {
				cal.add(Calendar.MONTH, 1);
				ps.setInt(1, loanId);
				ps.setDouble(2, emiAmount);
				ps.setDate(3, new java.sql.Date(cal.getTimeInMillis()));
				ps.executeUpdate();
			}
		} catch (Exception e) {
			System.out.println(e);

		}
	}

	public List<EmiSchedule> getEmiByLoan(int loanId) {
		List<EmiSchedule> list = new ArrayList<>();
		try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM emi_schedule WHERE loan_id=? ORDER BY due_date");
			ps.setInt(1, loanId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				EmiSchedule emi = new EmiSchedule();
				emi.setId(rs.getInt("id"));
				emi.setLoanId(rs.getInt("loan_id"));
				emi.setEmiAmount(rs.getDouble("emi_amount"));
				emi.setDueDate(rs.getDate("due_date"));
				emi.setStatus(rs.getString("status"));
				emi.setPaidDate(rs.getDate("paid_date"));
				list.add(emi);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public String payEmi(int emiId) {
		try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con
					.prepareStatement("UPDATE emi_schedule SET status='PAID', paid_date=CURDATE() WHERE id=?");

			ps.setInt(1, emiId);
			int n = ps.executeUpdate();

			if (n > 0) {
				status = "success";
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public List<Emi> getEmisByLoanId(int loanId) {
        List<Emi> list = new ArrayList<>();
        try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con
					.prepareStatement("SELECT * FROM emi_schedule WHERE loan_id = ? ORDER BY emi_number");
			ps.setInt(1, loanId);
			ResultSet rs=ps.executeQuery();
			
			while (rs.next()) {
                Emi emi = new Emi();
                emi.setEmiId(rs.getInt("emi_id"));
                emi.setLoanId(rs.getInt("loan_id"));
                emi.setEmiNumber(rs.getInt("emi_number"));
                emi.setEmiAmount(rs.getDouble("emi_amount"));
                emi.setDueDate(rs.getDate("due_date"));
                emi.setStatus(rs.getString("status"));
                list.add(emi);
            }
        }catch(Exception e) {
        	System.out.println(e);
        }
		return list;
	}

	@Override
	public String markEmiAsPaid(int emiId) {
		try {
			DbConnection dbc = new DbConnection();
			con = dbc.getConnection();
			PreparedStatement ps = con
					.prepareStatement("UPDATE emi_schedule SET status='PAID', payment_date=CURDATE() WHERE emi_id=?");
			 ps.setInt(1, emiId);
			 
			 int n = ps.executeUpdate();

				if (n > 0) {
					status = "success";
				}
			} catch (Exception e) {
				System.out.println(e);
			}
			return status;
		
	}

}
