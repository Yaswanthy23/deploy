package com.banking.bank.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.bank.entity.Customers;
import com.banking.bank.entity.User;
@Repository
public interface CustomersRepository extends JpaRepository<Customers, Integer>{
	Optional<Customers> findBySsn(String ssn);
	boolean existsBySsn(String ssn);
}
