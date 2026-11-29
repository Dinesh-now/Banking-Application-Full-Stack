package com.example.BankingApplicationFSD.service;

import java.util.List;
import com.example.BankingApplicationFSD.dto.LoanResponseDTO;

import org.springframework.stereotype.Service;

import com.example.BankingApplicationFSD.entity.Loan;
import com.example.BankingApplicationFSD.entity.User;
import com.example.BankingApplicationFSD.repository.LoanRepository;
import com.example.BankingApplicationFSD.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service
public class LoanService {
	
	private final LoanRepository loanRepository;
	private final UserRepository userRepository;
	
	public LoanService(LoanRepository loanRepository ,UserRepository userRepository) {
		this.loanRepository=loanRepository;
		this.userRepository=userRepository;
	}
	
	public Loan saveLoan(Loan loan, String email) {

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "User not found"));

	    loan.setUser(user);

	   
	    loan.setStatus("APPLIED");

	    return loanRepository.save(loan);
	}
	
	
	public List<Loan> getAllLoans(String email) {
	    return loanRepository.findByUserEmail(email);
	}
	
	
	public Loan getLoanById(int id, String email) {

	    Loan loan = loanRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Loan not found"));

	    if (!loan.getUser().getEmail().equals(email)) {
	        throw new ResponseStatusException(
	                HttpStatus.FORBIDDEN, "You cannot access this loan");
	    }

	    return loan;
	}
	
	public Loan updateLoan(int id, Loan loan, String email) {

	    Loan existingLoan = loanRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Loan not found"));

	    if (!existingLoan.getUser().getEmail().equals(email)) {
	        throw new ResponseStatusException(
	                HttpStatus.FORBIDDEN, "You cannot update this loan");
	    }

	    existingLoan.setAmount(loan.getAmount());
	    existingLoan.setInterestRate(loan.getInterestRate());

	    return loanRepository.save(existingLoan);
	}
	
	public LoanResponseDTO convertToDTO(Loan loan) {

	    return new LoanResponseDTO(
	            loan.getId(),
	            loan.getAmount(),
	            loan.getInterestRate(),
	            loan.getStatus(),
	            loan.getUser().getId(),
	            loan.getUser().getName(),
	            loan.getUser().getEmail()
	    );
	}
	
	public Loan updateLoanStatus(int id, String status) {

	    Loan loan = loanRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Loan not found"));

	    String currentStatus = loan.getStatus();

	    boolean validTransition =
	            ("APPLIED".equals(currentStatus) &&
	                    ("APPROVED".equals(status) || "REJECTED".equals(status)))
	            ||
	            ("APPROVED".equals(currentStatus) &&
	                    "DISBURSED".equals(status))
	            ||
	            ("DISBURSED".equals(currentStatus) &&
	                    "REPAID".equals(status));

	    if (!validTransition) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Invalid loan status transition");
	    }

	    loan.setStatus(status);

	    return loanRepository.save(loan);
	}
}
