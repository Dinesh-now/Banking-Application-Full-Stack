package com.example.BankingApplicationFSD.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BankingApplicationFSD.entity.Loan;

public interface LoanRepository  extends JpaRepository<Loan, Integer>{

	List<Loan> findByUserEmail(String email);
	Page<Loan> findByUserEmail(String email, Pageable pageable);
	List<Loan> findByUserEmailAndStatusIgnoreCase(String email, String status);
}

