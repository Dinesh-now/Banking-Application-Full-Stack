package com.example.BankingApplicationFSD.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

	    // 1. Check whether loan exists
	    Loan existingLoan = loanRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Loan not found"));

	    // 2. Check loan ownership
	    if (!existingLoan.getUser().getEmail().equals(email)) {
	        throw new ResponseStatusException(
	                HttpStatus.FORBIDDEN, "You cannot update this loan");
	    }

	    // 3. Only APPLIED loans can be updated
	    if (!"APPLIED".equalsIgnoreCase(existingLoan.getStatus())) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Only applied loans can be updated");
	    }

	    // 4. Validate loan amount
	    if (loan.getAmount() <= 0) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Loan amount must be greater than zero");
	    }

	    // 5. Validate interest rate
	    if (loan.getInterestRate() <= 0) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Interest rate must be greater than zero");
	    }

	    // 6. Update loan details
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
	
	public Page<LoanResponseDTO> getLoansWithPagination(
	        String email, int page, int size) {

	    Page<Loan> loans = loanRepository.findByUserEmail(
	            email, PageRequest.of(page, size));

	    return loans.map(this::convertToDTO);
	}
	
	public List<LoanResponseDTO> searchLoansByStatus(
	        String email, String status) {

	    if (status == null || status.isBlank()) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Loan status cannot be empty");
	    }

	    List<String> validStatuses = List.of(
	            "APPLIED", "APPROVED", "REJECTED",
	            "DISBURSED", "REPAID");

	    if (!validStatuses.contains(status.toUpperCase())) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Invalid loan status");
	    }

	    List<Loan> loans = loanRepository
	            .findByUserEmailAndStatusIgnoreCase(email, status);

	    return loans.stream()
	            .map(this::convertToDTO)
	            .toList();
	}
}
