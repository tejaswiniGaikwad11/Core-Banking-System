package com.bank.CBS.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.CBS.dto.AccountRequest;
import com.bank.CBS.dto.AccountResponse;
import com.bank.CBS.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}
	
	@PostMapping
	public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest accountRequest){
		AccountResponse accountResponse=accountService.createAccount(accountRequest);
			return new ResponseEntity<>(accountResponse, HttpStatus.CREATED);
		
	}
	//Get by Id
	@GetMapping("/{id}")
	public ResponseEntity<AccountResponse> getAccountById(@PathVariable int id){
		AccountResponse resp=accountService.getAccountById(id);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	
	//Get All accounts
	@GetMapping("/all")
	public ResponseEntity<List<AccountResponse>> getAllAccount(){
		List<AccountResponse> response=accountService.getAllAccount();
		return ResponseEntity.ok(response);
	}
	
	//Update account
	@PutMapping("/{id}")
	public ResponseEntity<AccountResponse> updateAccount(@PathVariable int id,
														@RequestBody AccountRequest request){
		
		AccountResponse resp=accountService.updateAccount(id, request);
		return new ResponseEntity<>(resp,HttpStatus.OK);
		
	}
	
	//Delete account
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable int id){
		//here i want return something from service which is stoar in variable or anything ie before assignment
		String response=accountService.deleteAccount(id);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
}
