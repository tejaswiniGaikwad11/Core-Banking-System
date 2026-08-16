package com.bank.CBS.dto;

import java.math.BigDecimal;

public class DepositRequest {

	private int accountId;

    private BigDecimal amount;

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
   
    
}
