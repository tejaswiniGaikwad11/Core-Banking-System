package com.bank.CBS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.CBS.entity.Account;

public interface AccountRepository extends JpaRepository<Account,Integer>{
	

}
