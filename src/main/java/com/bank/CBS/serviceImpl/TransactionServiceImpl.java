package com.bank.CBS.serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.CBS.dto.DepositRequest;
import com.bank.CBS.dto.TransactionResponse;
import com.bank.CBS.dto.TransferRequest;
import com.bank.CBS.dto.WithdrawRequest;
import com.bank.CBS.entity.Account;
import com.bank.CBS.entity.Transaction;
import com.bank.CBS.enums.TransactionType;
import com.bank.CBS.exception.AccountNotFoundException;
import com.bank.CBS.exception.InsufficientBalanceException;
import com.bank.CBS.repository.AccountRepository;
import com.bank.CBS.repository.TransactionRepository;
import com.bank.CBS.service.TransactionService;

import jakarta.transaction.Transactional;

@Service
public class TransactionServiceImpl implements TransactionService {

	private final TransactionRepository transactionRepository;
	private final AccountRepository accountRepository;
	public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
		this.transactionRepository = transactionRepository;
		this.accountRepository = accountRepository;
	}
	@Override
	public TransactionResponse deposite(DepositRequest request) {
		Account acc=accountRepository.findById(request.getAccountId()).orElseThrow(() -> new AccountNotFoundException("Account not found with id "));
		
		System.out.println(acc.getBalance());
		System.out.println(request.getAmount());
		
		acc.setBalance(acc.getBalance().add(request.getAmount()));
		accountRepository.save(acc);
		
		//is for inserting new row- every deposite/withdraw/transfer
		Transaction transaction = new Transaction();
		transaction.setAmount(request.getAmount());//amount coming from request
		transaction.setTransactionType(TransactionType.DEPOSIT);
		transaction.setTransactionDate(LocalDateTime.now());
		transaction.setDescription("Amount deposited");
		transaction.setAccount(acc);
		
		Transaction updatedTransaction=transactionRepository.save(transaction);
		
		TransactionResponse response = new TransactionResponse();
		
		response.setTransactionId(updatedTransaction.getTransactionId());
		response.setAmount(updatedTransaction.getAmount());
		response.setTransactionType(updatedTransaction.getTransactionType());
		response.setMessage("Amount deposited successfully");
		 
		return response;
		
	}
	
	@Override
	public TransactionResponse withdraw(WithdrawRequest request) {
		Account acc=accountRepository.findById(request.getAccountId()).orElseThrow(()-> new AccountNotFoundException("Account not found with id "));
		
		//check Balance
		//BigDecimal is an object so cant do -> if(acc.getBalance() < request.getAmount()) 
		
			//If account balance is less than the withdrawal amount, throw the exception.
			if(acc.getBalance().compareTo(request.getAmount()) < 0 ) {
			throw new InsufficientBalanceException("Insufficient Balance");
			}
			
			acc.setBalance(acc.getBalance().subtract(request.getAmount()));
			accountRepository.save(acc);
			
			Transaction tr=new Transaction();
			tr.setAmount(request.getAmount());
			tr.setDescription("Amount withdraw");
			tr.setTransactionDate(LocalDateTime.now());
			tr.setTransactionType(TransactionType.WITHRAW);
			tr.setAccount(acc);
		
			Transaction updatedTr =transactionRepository.save(tr);
			
			TransactionResponse response=new TransactionResponse();
			response.setTransactionId(updatedTr.getTransactionId());
			response.setAmount(updatedTr.getAmount());
			response.setTransactionType(updatedTr.getTransactionType());
			response.setMessage("Amount withdraw successfully");
			
			return response;
	}
	
	@Transactional
	@Override
	public TransactionResponse transfer(TransferRequest request) {
		
		//find sender
		Account sender=accountRepository.findById(request.getFromAccountId()).orElseThrow(() -> new AccountNotFoundException("Sender account not found with id "));
		//find reciever
		Account reciever=accountRepository.findById(request.getToAccountId()).orElseThrow(() -> new AccountNotFoundException("Reciever account not found with id "));
		
		//check Balance
		if(sender.getBalance().compareTo(request.getAmount())<0) {
			throw new InsufficientBalanceException("Insufficient Balance");
		}
		
		//debit sender
		sender.setBalance(sender.getBalance().subtract(request.getAmount()));
		
		//credit reciever
		reciever.setBalance(reciever.getBalance().add(request.getAmount()));
		
		//Save transaction
		accountRepository.save(sender);
		accountRepository.save(reciever);
		
		//creating transaction
		//here transactionId is not yet set
		Transaction transaction = new Transaction();
			transaction.setAmount(request.getAmount());
			transaction.setTransactionType(TransactionType.TRANSFER);
			transaction.setTransactionDate(LocalDateTime.now());
			transaction.setDescription("Amount transfered");
			transaction.setAccount(sender);
		
			Transaction savedTransaction = transactionRepository.save(transaction);
			//After saving data in transaction table, transactionId is generated.So savedTransaction contains transactionId = 15
			
			
		TransactionResponse response = new TransactionResponse();
			response.setTransactionId(savedTransaction.getTransactionId());
			response.setTransactionType(savedTransaction.getTransactionType());
			response.setAmount(savedTransaction.getAmount());
			response.setMessage("Amount transferred successfully");

				return response;
	}
	@Override
	public List<TransactionResponse> getTransactionHistory(int accountId) {
		
		List<Transaction> transactionList= transactionRepository.findByAccountId(accountId);
		
		//empty response list
		List<TransactionResponse> responseListEmpty= new ArrayList<>();
		
		for(Transaction transaction : transactionList){
			TransactionResponse response = new TransactionResponse();
			response.setTransactionId(transaction.getTransactionId());
			response.setTransactionType(transaction.getTransactionType());
			response.setAmount(transaction.getAmount());
			response.setMessage(transaction.getDescription());
			
			responseListEmpty.add(response);
			
			
		}
		return responseListEmpty;
		
	}
	
}
