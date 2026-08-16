package com.bank.CBS.dto;

import java.math.BigDecimal;

import com.bank.CBS.enums.TransactionType;

public class TransactionResponse {

	 private int transactionId;

	    private TransactionType transactionType;

	    private BigDecimal amount;

	    private String message;

		public int getTransactionId() {
			return transactionId;
		}

		public void setTransactionId(int transactionId) {
			this.transactionId = transactionId;
		}

		public TransactionType getTransactionType() {
			return transactionType;
		}

		public void setTransactionType(TransactionType transactionType) {
			this.transactionType = transactionType;
		}

		public BigDecimal getAmount() {
			return amount;
		}

		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}
	   
	
}
