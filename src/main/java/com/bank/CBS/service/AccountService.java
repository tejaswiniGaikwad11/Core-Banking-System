package com.bank.CBS.service;

import java.util.List;

import com.bank.CBS.dto.AccountRequest;
import com.bank.CBS.dto.AccountResponse;

public interface AccountService {

	AccountResponse createAccount(AccountRequest request);
	AccountResponse getAccountById(int id);
	List<AccountResponse> getAllAccount();
	AccountResponse updateAccount(int id,AccountRequest accountRequest);
	String deleteAccount(int id);
}
