package com.banking.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.bank.entity.Roles;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {

}
