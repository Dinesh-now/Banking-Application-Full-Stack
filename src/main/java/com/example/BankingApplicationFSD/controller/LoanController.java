package com.example.BankingApplicationFSD.controller;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import com.example.BankingApplicationFSD.dto.LoanStatusUpdateDTO;
import com.example.BankingApplicationFSD.dto.LoanResponseDTO;
import com.example.BankingApplicationFSD.dto.LoanRequestDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.BankingApplicationFSD.entity.Loan;
import com.example.BankingApplicationFSD.service.LoanService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
@RestController
public class LoanController {
	
	private final LoanService loanService;
	
	public LoanController(LoanService loanService) {
		this.loanService=loanService;
	}
	
	@PostMapping("/loans")
	public LoanResponseDTO createLoan( @Valid
	        @RequestBody LoanRequestDTO request,
	        Authentication authentication) {

	    Loan loan = new Loan();
	    loan.setAmount(request.getAmount());
	    loan.setInterestRate(request.getInterestRate());

	    Loan savedLoan = loanService.saveLoan(
	            loan,
	            authentication.getName()
	    );

	    return loanService.convertToDTO(savedLoan);
	}
	
	@GetMapping("/loans")
	public List<LoanResponseDTO> getAllLoans(Authentication authentication) {

	    return loanService.getAllLoans(authentication.getName())
	            .stream()
	            .map(loanService::convertToDTO)
	            .toList();
	}
	
	@GetMapping("/loans/{id}")
	public LoanResponseDTO getLoanById(
	        @PathVariable int id,
	        Authentication authentication) {

	    Loan loan = loanService.getLoanById(
	            id,
	            authentication.getName()
	    );

	    return loanService.convertToDTO(loan);
	}
	
	@PutMapping("/loans/{id}")
	public LoanResponseDTO updateLoan(
	        @PathVariable int id,
	        @RequestBody LoanRequestDTO request,
	        Authentication authentication) {

	    Loan loan = new Loan();
	    loan.setAmount(request.getAmount());
	    loan.setInterestRate(request.getInterestRate());

	    Loan updatedLoan = loanService.updateLoan(
	            id,
	            loan,
	            authentication.getName()
	    );

	    return loanService.convertToDTO(updatedLoan);
	}
	
	@PutMapping("/admin/loans/{id}/status")
	public LoanResponseDTO updateLoanStatus(
	        @PathVariable int id,
	        @RequestBody LoanStatusUpdateDTO request) {

	    Loan updatedLoan = loanService.updateLoanStatus(
	            id,
	            request.getStatus()
	    );

	    return loanService.convertToDTO(updatedLoan);
	}
	
	@GetMapping("loans/pagination")
	public Page<LoanResponseDTO> getLoansWithPagination(
	        Authentication authentication,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size) {

	    return loanService.getLoansWithPagination(
	            authentication.getName(), page, size);
	}
	
	
	@GetMapping("/loans/search")
	public List<LoanResponseDTO> searchLoansByStatus(
	        Authentication authentication,
	        @RequestParam String status) {

	    return loanService.searchLoansByStatus(
	            authentication.getName(), status);
	}
}
