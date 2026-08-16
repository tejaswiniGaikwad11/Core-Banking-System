package com.bank.CBS.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.CBS.dto.AccountRequest;
import com.bank.CBS.dto.AccountResponse;
import com.bank.CBS.entity.Account;
import com.bank.CBS.enums.AccountStatus;
import com.bank.CBS.exception.AccountNotFoundException;
import com.bank.CBS.repository.AccountRepository;
import com.bank.CBS.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService{
	
	private final AccountRepository accountRepository;
	
	public AccountServiceImpl(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}


	@Override
	public AccountResponse createAccount(AccountRequest accountRequest) {
		//DTO -> ENTITY
		Account account=new Account();
			account.setAccountHolderName(accountRequest.getAccountHolderName());
			account.setBalance(accountRequest.getInitialBalance() != null ? accountRequest.getInitialBalance() : BigDecimal.ZERO);
			account.setAccountNumber(generateAccountNumber());
			account.setCreatedAt(LocalDateTime.now());
			account.setAccountStatus(AccountStatus.ACTIVE);
			account.setAccountType(accountRequest.getAccountType());
			account.setEmail(accountRequest.getEmail());
			//account.setMobileNo(account.getMobileNo());//NULL->Because the value comes from the Request DTO, not from the empty Entity.
			account.setMobileNo(accountRequest.getMobileNo());
			
		//SAVE ENTITY	
			System.out.println(accountRequest);
			System.out.println(accountRequest.getMobileNo());
		Account savedAccount = accountRepository.save(account);
		
		//After saving, it may contain values that were not present before saving, such as:Generated id/values
		//We pass savedAccount to mapToResponse() because it contains the latest data returned by the database after saving.
		//ENTITY -> RESPONSE DTO
		return mapToResponse(savedAccount);//Convert Entity → Response DTO
	}

	private String generateAccountNumber() {
		return "ACC" + System.currentTimeMillis();
	}
	
	private AccountResponse mapToResponse(Account account) {
		
		AccountResponse accountResponse=new AccountResponse();
			accountResponse.setId(account.getId());
			accountResponse.setAccountNumber(account.getAccountNumber());
			accountResponse.setAccountHolderName(account.getAccountHolderName());
			accountResponse.setBalance(account.getBalance());
			accountResponse.setCreatedAt(account.getCreatedAt());
			accountResponse.setAccountStatus(AccountStatus.ACTIVE);
			accountResponse.setAccountType(account.getAccountType());
			accountResponse.setEmail(account.getEmail());
			accountResponse.setMobileNo(account.getMobileNo());
			
		    return accountResponse;
	}


	@Override
	public AccountResponse getAccountById(int id) {
		Account acc=accountRepository.findById(id).orElseThrow(()-> new AccountNotFoundException("Account not found with id "+id));
		
		AccountResponse resp=new AccountResponse();
		resp.setId(acc.getId());
		resp.setAccountNumber(acc.getAccountNumber());
		resp.setAccountHolderName(acc.getAccountHolderName());
		resp.setAccountType(acc.getAccountType());
		resp.setAccountStatus(acc.getAccountStatus());
		resp.setBalance(acc.getBalance());
		resp.setEmail(acc.getEmail());
		resp.setMobileNo(acc.getMobileNo());
		return resp;
		
	}

	@Override
	public List<AccountResponse> getAllAccount() {
		
		List<Account> accounts=accountRepository.findAll();
		
		List<AccountResponse> responseList = new ArrayList<>();
		for (Account account : accounts) {

	        AccountResponse resp = new AccountResponse();
		resp.setId(account.getId());
		resp.setAccountNumber(account.getAccountNumber());
		resp.setAccountHolderName(account.getAccountHolderName());
		resp.setAccountType(account.getAccountType());
		resp.setAccountStatus(account.getAccountStatus());
		resp.setBalance(account.getBalance());
		resp.setEmail(account.getEmail());
		resp.setMobileNo(account.getMobileNo());
		responseList.add(resp);
		
	}
		return responseList;

}

	@Override
	public AccountResponse updateAccount(int id, AccountRequest accountRequest) {
		//account contains data- id given by user, stoar in account entity account
		Account account  = accountRepository.findById(id).orElseThrow(()-> new AccountNotFoundException("Account not found with id "+id));
		
		account.setAccountHolderName(accountRequest.getAccountHolderName());
	    account.setAccountType(accountRequest.getAccountType());
	    account.setEmail(accountRequest.getEmail());
	    account.setMobileNo(accountRequest.getMobileNo());
	    
	    Account updatedAccount=accountRepository.save(account);
	    
	    AccountResponse response = new AccountResponse();

	    response.setAccountNumber(updatedAccount.getAccountNumber());
	    response.setAccountHolderName(updatedAccount.getAccountHolderName());
	    response.setAccountType(updatedAccount.getAccountType());
	    response.setBalance(updatedAccount.getBalance());
	    response.setAccountStatus(updatedAccount.getAccountStatus());
	    response.setEmail(updatedAccount.getEmail());
	    response.setMobileNo(updatedAccount.getMobileNo());
	    
	    return response;
		
	}


	@Override
	public String deleteAccount(int id) {
		Account account=accountRepository.findById(id).orElseThrow(() -> new AccountNotFoundException("Account not found with id "+id));
		accountRepository.deleteById(id);
		return "Account deleted successfully";
	}
	
}
