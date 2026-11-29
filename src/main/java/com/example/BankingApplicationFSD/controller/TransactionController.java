package com.example.BankingApplicationFSD.controller;
import org.springframework.security.core.Authentication;

import java.util.stream.Collectors;
import java.util.List;
import com.example.BankingApplicationFSD.dto.TransactionResponseDTO;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BankingApplicationFSD.entity.Transaction;
import com.example.BankingApplicationFSD.service.TransactionService;

@RestController
public class TransactionController {
	
	private final TransactionService transactionService;
	
	public TransactionController(TransactionService transactionService) {
		this.transactionService=transactionService;
	}
	@PostMapping("/transactions")
	public TransactionResponseDTO createTransaction(
	        @RequestBody Transaction transaction,
	        Authentication authentication) {

	    Transaction savedTransaction = transactionService.saveTransaction(
	            transaction,
	            authentication.getName()
	    );

	    return transactionService.convertToDTO(savedTransaction);
	}
	
	@GetMapping("/transactions")
	public List<TransactionResponseDTO> getAllTransactions(
	        Authentication authentication) {

	    return transactionService
	            .getTransactionsByUserEmail(authentication.getName())
	            .stream()
	            .map(transactionService::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	@GetMapping("/transactions/{id}")
	public TransactionResponseDTO getTransactionById(
	        @PathVariable int id,
	        Authentication authentication) {

	    Transaction transaction = transactionService.getTransactionById(
	            id, authentication.getName());

	    return transactionService.convertToDTO(transaction);
	}
	@PutMapping("/transactions/{id}")
	public TransactionResponseDTO updateTransaction(
	        @PathVariable int id,
	        @RequestBody Transaction transaction,
	        Authentication authentication) {

	    Transaction updatedTransaction = transactionService.updateTransaction(
	            id,
	            transaction,
	            authentication.getName()
	    );

	    return transactionService.convertToDTO(updatedTransaction);
	}
	@PostMapping("/accounts/{accountId}/deposit")
	public TransactionResponseDTO deposit(
	        @PathVariable int accountId,
	        @RequestParam double amount,
	        Authentication authentication) {

	    Transaction transaction = transactionService.deposit(
	            accountId,
	            amount,
	            authentication.getName()
	    );

	    return transactionService.convertToDTO(transaction);
	}
	@PostMapping("/accounts/{accountId}/withdraw")
	public TransactionResponseDTO withdraw(
	        @PathVariable int accountId,
	        @RequestParam double amount,
	        Authentication authentication) {

	    Transaction transaction = transactionService.withdraw(
	            accountId,
	            amount,
	            authentication.getName()
	    );

	    return transactionService.convertToDTO(transaction);
	}
	
	@PostMapping("/accounts/transfer")
	public String transfer(
	        @RequestParam int fromAccountId,
	        @RequestParam int toAccountId,
	        @RequestParam double amount,
	        Authentication authentication) {

	    return transactionService.transfer(
	            fromAccountId,
	            toAccountId,
	            amount,
	            authentication.getName());
	}
	
	@GetMapping("/pagination")
	public Page<TransactionResponseDTO> getTransactionsWithPagination(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        Authentication authentication) {

	    return transactionService.getTransactionsWithPagination(
	            page,
	            size,
	            authentication.getName()
	    ).map(transactionService::convertToDTO);
	}
	
	@GetMapping("/transactions/search")
	public List<TransactionResponseDTO> searchTransactionsByType(
	        @RequestParam String type,
	        Authentication authentication) {

	    return transactionService.searchTransactionsByType(
	            type,
	            authentication.getName()
	    ).stream()
	     .map(transactionService::convertToDTO)
	     .collect(Collectors.toList());
	}
}
