package com.bank.CBS.service;

import java.util.List;

import com.bank.CBS.dto.DepositRequest;
import com.bank.CBS.dto.TransactionResponse;
import com.bank.CBS.dto.TransferRequest;
import com.bank.CBS.dto.WithdrawRequest;
import com.bank.CBS.entity.Transaction;

public interface TransactionService {

	TransactionResponse deposite(DepositRequest request);
	
	TransactionResponse withdraw(WithdrawRequest request);
	
	TransactionResponse transfer(TransferRequest request);

	List<TransactionResponse> getTransactionHistory(int id);
}
