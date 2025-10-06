package com.banking.bank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.bank.entity.Transactions;
@Repository
public interface TransactionsRepository extends JpaRepository<Transactions, Integer> {
	List<Transactions> findByFromAccountAccountIdOrToAccountAccountId(Long fromId, Long toId);
}
