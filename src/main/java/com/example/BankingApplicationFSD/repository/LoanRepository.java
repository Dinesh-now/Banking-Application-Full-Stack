package com.example.BankingApplicationFSD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BankingApplicationFSD.entity.Loan;

public interface LoanRepository  extends JpaRepository<Loan, Integer>{

	List<Loan> findByUserEmail(String email);
}
