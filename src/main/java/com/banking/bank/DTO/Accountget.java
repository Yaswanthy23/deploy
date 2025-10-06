package com.banking.bank.DTO;

import java.time.LocalDateTime;

import com.banking.bank.Enums.AccountStatus;
import com.banking.bank.Enums.AccountType;

public class Accountget {
	private long account_id;
	private int cust_id;
	private String first_name;
	private String last_name;
	private AccountType type;
	private AccountStatus status;
	private LocalDateTime date;
	private double balance;
	
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getAccount_id() {
		return account_id;
	}
	public void setAccount_id(long account_id) {
		this.account_id = account_id;
	}
	public int getCust_id() {
		return cust_id;
	}
	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public AccountType getType() {
		return type;
	}
	public void setType(AccountType type) {
		this.type = type;
	}
	public AccountStatus getStatus() {
		return status;
	}
	public void setStatus(AccountStatus status) {
		this.status = status;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public Accountget(long account_id, int cust_id, String first_name, String last_name, AccountType type,
			AccountStatus status, LocalDateTime date,double balance) {
		this.account_id = account_id;
		this.cust_id = cust_id;
		this.first_name = first_name;
		this.last_name = last_name;
		this.type = type;
		this.status = status;
		this.date = date;
		this.balance=balance;
	}
	public Accountget() {
	}
	

}
