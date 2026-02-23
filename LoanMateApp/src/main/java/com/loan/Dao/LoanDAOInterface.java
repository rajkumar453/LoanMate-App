package com.loan.Dao;

import java.util.List;

import com.loan.model.LoanApplication;

public interface LoanDAOInterface {
 public String applyLoan(LoanApplication loan);
 public List<LoanApplication> getLoansByUser(int userId);
 public List<LoanApplication> getAllLoans();
 public String updateLoanStatus(int loanId,String status,double interestRate);
 public LoanApplication getLoanById(int loanId);
}
