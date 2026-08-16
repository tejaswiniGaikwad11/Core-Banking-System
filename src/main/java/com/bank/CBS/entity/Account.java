package com.bank.CBS.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.bank.CBS.enums.AccountStatus;
import com.bank.CBS.enums.AccountType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Account {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Id;
	
	 @Column(unique = true)
	 String accountNumber;
	
	 String accountHolderName;
	 
	 @Enumerated(EnumType.STRING)
	 private AccountType accountType;
	 
	 BigDecimal balance;
	 String mobileNo;
	 String email;
	 
	 @Enumerated(EnumType.STRING)
	 private AccountStatus accountStatus;
	 
	 LocalDateTime createdAt;
	 LocalDateTime updatedAt;
	 public int getId() {
		 return Id;
	 }
	 public void setId(int id) {
		 Id = id;
	 }
	 public String getAccountNumber() {
		 return accountNumber;
	 }
	 public void setAccountNumber(String accountNumber) {
		 this.accountNumber = accountNumber;
	 }
	 public String getAccountHolderName() {
		 return accountHolderName;
	 }
	 public void setAccountHolderName(String accountHolderName) {
		 this.accountHolderName = accountHolderName;
	 }
	 public AccountType getAccountType() {
		 return accountType;
	 }
	 public void setAccountType(AccountType accountType) {
		 this.accountType = accountType;
	 }
	 public BigDecimal getBalance() {
		 return balance;
	 }
	 public void setBalance(BigDecimal balance) {
		 this.balance = balance;
	 }
	 
	 public String getMobileNo() {
		return mobileNo;
	}
	 public void setMobileNo(String mobileNo) {
		 this.mobileNo = mobileNo;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public AccountStatus getAccountStatus() {
		 return accountStatus;
	 }
	 public void setAccountStatus(AccountStatus accountStatus) {
		 this.accountStatus = accountStatus;
	 }
	 public LocalDateTime getCreatedAt() {
		 return createdAt;
	 }
	 public void setCreatedAt(LocalDateTime createdAt) {
		 this.createdAt = createdAt;
	 }
	 public LocalDateTime getUpdatedAt() {
		 return updatedAt;
	 }
	 public void setUpdatedAt(LocalDateTime updatedAt) {
		 this.updatedAt = updatedAt;
	 }
	 
	 
	 
	 
	 
	 
}
