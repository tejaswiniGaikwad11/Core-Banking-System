package com.bank.CBS.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.CBS.dto.DepositRequest;
import com.bank.CBS.dto.TransactionResponse;
import com.bank.CBS.dto.TransferRequest;
import com.bank.CBS.dto.WithdrawRequest;
import com.bank.CBS.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

	TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}
	
	@PostMapping("/deposit")
	public ResponseEntity<TransactionResponse> deposit(@RequestBody DepositRequest request){
		TransactionResponse response=transactionService.deposite(request);
		return new ResponseEntity<>(response,HttpStatus.OK);
		
	}
	
	@PostMapping("/withdraw")
	public ResponseEntity<TransactionResponse> withraw(@RequestBody WithdrawRequest request){
		TransactionResponse	response=transactionService.withdraw(request);
		return new ResponseEntity<>(response,HttpStatus.OK);
		
	}
	
	@PostMapping("/transfer")
	public ResponseEntity<TransactionResponse> transfer(@RequestBody TransferRequest transferRequest){
		TransactionResponse response=transactionService.transfer(transferRequest);
		return new ResponseEntity<>(response,HttpStatus.OK);
		
	}
	
	@GetMapping("/account/{accountId}")
	public ResponseEntity<List<TransactionResponse>> getTransactionHistory(@PathVariable int accountId){
		List<TransactionResponse> response=transactionService.getTransactionHistory(accountId);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
}
