package com.loan.Dao;

import java.util.List;

import com.loan.model.Emi;
import com.loan.model.EmiSchedule;

public interface EmiDAOInterface {

    public void generateEmiSchedule(int loanId, double emiAmount, int tenure);
    public List<EmiSchedule> getEmiByLoan(int loanId);
    public String payEmi(int emiId);
    public List<Emi> getEmisByLoanId(int loanId);
    public String markEmiAsPaid(int emiId);
}
