package com.loan.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.loan.model.LoanApplication;
import com.loan.utility.DbConnection;

public class LoanDAO  implements LoanDAOInterface{
	Connection con=null;
	String status="fail";     
   public String applyLoan(LoanApplication loan) {
	  
	   try {
			DbConnection dbc=new DbConnection();
			con=dbc.getConnection();
			PreparedStatement ps=con.prepareStatement("INSERT INTO loan_applications(user_id, loan_type, amount, tenure, status, applied_date) " +"VALUES (?, ?, ?, ?, 'PENDING', CURDATE())");
			ps.setInt(1, loan.getUserId());
			ps.setString(2,loan.getLoanType());
			ps.setDouble(3, loan.getAmount());
			ps.setInt(4, loan.getTenure());
			ps.setString(5,loan.getStatus());
			
			
			int n=ps.executeUpdate();
			if(n>0) {
				status="success";
			}
		}catch(Exception e) {
			System.out.println(e);
		}
			return status;
		}

	   public List<LoanApplication> getLoansByUser(int userId){
		   List<LoanApplication> list = new ArrayList<>();
		   try {
				DbConnection dbc=new DbConnection();
				con=dbc.getConnection();
				PreparedStatement ps=con.prepareStatement("SELECT * FROM loan_applications WHERE user_id=? ORDER BY applied_date DESC");
				ps.setInt(1, userId);
				ResultSet rs=ps.executeQuery();
				
				while(rs.next()) {
					LoanApplication loan=new LoanApplication();
					
					loan.setId(rs.getInt("id"));
	                loan.setUserId(rs.getInt("user_id"));
	                loan.setLoanType(rs.getString("loan_type"));
	                loan.setAmount(rs.getDouble("amount"));
	                loan.setTenure(rs.getInt("tenure"));
	                loan.setStatus(rs.getString("status"));
	                loan.setAppliedDate(rs.getDate("applied_date"));
	                loan.setApprovedDate(rs.getDate("approved_date"));
	                loan.setInterestRate(rs.getDouble("interest_rate"));
	                list.add(loan);
				}
		   } catch (Exception e) {
			   System.out.println(e);
		   }
		   return list;
	   }
	   
	   public List<LoanApplication> getAllLoans(){
		   List<LoanApplication> list=new ArrayList<>();
		   try {
				DbConnection dbc=new DbConnection();
				con=dbc.getConnection();
				PreparedStatement ps=con.prepareStatement("SELECT * FROM loan_applications ORDER BY applied_date DESC ");
				ResultSet rs=ps.executeQuery();
				
				while(rs.next()) {
					 LoanApplication loan = new LoanApplication();
		                loan.setId(rs.getInt("id"));
		                loan.setUserId(rs.getInt("user_id"));
		                loan.setLoanType(rs.getString("loan_type"));
		                loan.setAmount(rs.getDouble("amount"));
		                loan.setTenure(rs.getInt("tenure"));
		                loan.setStatus(rs.getString("status"));
		                loan.setAppliedDate(rs.getDate("applied_date"));
		                loan.setApprovedDate(rs.getDate("approved_date"));
		                loan.setInterestRate(rs.getDouble("interest_rate"));
		                list.add(loan);
				}
		   }catch(Exception e) {
			   System.out.println(e);
		   }
		   return list;
		  
	   }
	   
	   public String updateLoanStatus(int loanId,String status,double interestRate) {
		   try {
				DbConnection dbc=new DbConnection();
				con=dbc.getConnection();
				PreparedStatement ps=con.prepareStatement("update loan_applications SET status=?, approved_date=CURDATE(), interest_rate=? WHERE id=?");
				ps.setString(1, status);
				ps.setDouble(2, interestRate);
				ps.setInt(3, loanId);
				
				int n=ps.executeUpdate();
				
				if(n>0) {
					status="success";   
				}
		   }catch(Exception e) {
			   System.out.println(e);
		   }
		   return status;
	   }

	   @Override
	   public LoanApplication getLoanById(int loanId) {
		 
		   LoanApplication loan = null;
	   
		   try {
				DbConnection dbc=new DbConnection();
				con=dbc.getConnection();
				PreparedStatement ps=con.prepareStatement("SELECT * FROM loan_applications WHERE id=?");
				ps.setInt(1, loanId);
				ResultSet rs=ps.executeQuery();
				 if (rs.next()) {
			            loan = new LoanApplication();
			            loan.setId(rs.getInt("id"));
			            loan.setUserId(rs.getInt("user_id"));
			            loan.setLoanType(rs.getString("loan_type"));
			            loan.setAmount(rs.getDouble("amount"));
			            loan.setTenure(rs.getInt("tenure"));
			            loan.setStatus(rs.getString("status"));
			            loan.setAppliedDate(rs.getDate("applied_date"));
			            loan.setApprovedDate(rs.getDate("approved_date"));
			            loan.setInterestRate(rs.getDouble("interest_rate"));
			        }
		   }catch(Exception e) {
			   System.out.println(e);
		   }
		return loan;
	   }
	   
}
	   
   
   
   
