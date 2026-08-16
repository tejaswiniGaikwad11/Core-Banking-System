package com.bank.CBS.dto;

import java.math.BigDecimal;

import com.bank.CBS.enums.AccountStatus;
import com.bank.CBS.enums.AccountType;

public class AccountRequest {

	private String accountHolderName;
    private BigDecimal initialBalance;
    private AccountType accountType;
    private String email;
    private String mobileNo;
    private AccountStatus accountStatus;
    
    
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public BigDecimal getInitialBalance() {
		return initialBalance;
	}
	public void setInitialBalance(BigDecimal initialBalance) {
		this.initialBalance = initialBalance;
	}
	
	public AccountType getAccountType() {
		return accountType;
	}
	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
		
	}
	public AccountStatus getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(AccountStatus accountStatus) {
		this.accountStatus = accountStatus;
	}
	@Override
	public String toString() {
		return "AccountRequest [accountHolderName=" + accountHolderName + ", initialBalance=" + initialBalance + "]";
	}
    
    
	
}
