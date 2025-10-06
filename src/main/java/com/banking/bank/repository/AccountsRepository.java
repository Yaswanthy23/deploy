package com.banking.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.bank.entity.Accounts;
@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long>{
	 List<Accounts> findByCustomerCustomerId(long customerId);
}
