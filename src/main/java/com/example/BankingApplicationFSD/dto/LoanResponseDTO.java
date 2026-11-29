package com.example.BankingApplicationFSD.dto;

public class LoanResponseDTO {

	private int id;
	private double amount;
	private double interestRate;
	private String status;
	private int userId;
	private String userName;
	private String userEmail;

	public LoanResponseDTO() {
	}

	public LoanResponseDTO(int id, double amount, double interestRate, String status, int userId, String userName,
			String userEmail) {

		this.id = id;
		this.amount = amount;
		this.interestRate = interestRate;
		this.status = status;
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

}
