package com.banking.bank.DTO;

import com.banking.bank.Enums.TransactionType;

public class Transaction {
	private long fromacc_id;
	private long toacc_id;
	private double amount;
	private TransactionType type;
	private int user_id;
	private String username;
	public long getFromacc_id() {
		return fromacc_id;
	}
	public void setFromacc_id(long fromacc_id) {
		this.fromacc_id = fromacc_id;
	}
	public long getToacc_id() {
		return toacc_id;
	}
	public void setToacc_id(long toacc_id) {
		this.toacc_id = toacc_id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double account) {
		this.amount = account;
	}
	public TransactionType getType() {
		return type;
	}
	public void setType(TransactionType type) {
		this.type = type;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Transaction(long fromacc_id, long toacc_id, double amount, TransactionType type, int user_id,
			String username) {
		this.fromacc_id = fromacc_id;
		this.toacc_id = toacc_id;
		this.amount = amount;
		this.type = type;
		this.user_id = user_id;
		this.username = username;
	}
	public Transaction() {
	}
	
	
	

}
