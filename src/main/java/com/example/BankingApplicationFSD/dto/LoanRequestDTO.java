package com.example.BankingApplicationFSD.dto;

import jakarta.validation.constraints.Positive;

public class LoanRequestDTO {

	@Positive(message = "Loan amount must be greater than zero")
	private double amount;

	@Positive(message = "Interest rate must be greater than zero")
	private double interestRate;

	public LoanRequestDTO() {
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
}
