package com.loan.utility;

public class EmiCalculator {

	  public static double calculateEmi(double principal, double annualRate, int tenureMonths) {
	        double monthlyRate = annualRate / 12 / 100;
	        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
	                     (Math.pow(1 + monthlyRate, tenureMonths) - 1);
	        return Math.round(emi * 100.0) / 100.0;
	  }
}
