package com.banking.bank.DTO;

import java.time.LocalDateTime;

import com.banking.bank.Enums.TransactionStatus;
import com.banking.bank.Enums.TransactionType;

public class Transactionget {
	private Integer transactionId;
	private long from_acc_id;
	private long to_acc_id;
	private double amount;
	private TransactionType transactiontype;
	private TransactionStatus status;
	private String description;
	private LocalDateTime Transaction_time;
	public Integer getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(Integer transactionId) {
		this.transactionId = transactionId;
	}
	public long getFrom_acc_id() {
		return from_acc_id;
	}
	public void setFrom_acc_id(long from_acc_id) {
		this.from_acc_id = from_acc_id;
	}
	public long getTo_acc_id() {
		return to_acc_id;
	}
	public void setTo_acc_id(long to_acc_id) {
		this.to_acc_id = to_acc_id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public TransactionType getTransactiontype() {
		return transactiontype;
	}
	public void setTransactiontype(TransactionType transactiontype) {
		this.transactiontype = transactiontype;
	}
	public TransactionStatus getStatus() {
		return status;
	}
	public void setStatus(TransactionStatus status) {
		this.status = status;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDateTime getTransaction_time() {
		return Transaction_time;
	}
	public void setTransaction_time(LocalDateTime transaction_time) {
		Transaction_time = transaction_time;
	}
	public Transactionget(Integer transactionId, long from_acc_id, long to_acc_id, double amount,
			TransactionType transactiontype, TransactionStatus status, String description,
			LocalDateTime transaction_time) {
		this.transactionId = transactionId;
		this.from_acc_id = from_acc_id;
		this.to_acc_id = to_acc_id;
		this.amount = amount;
		this.transactiontype = transactiontype;
		this.status = status;
		this.description = description;
		Transaction_time = transaction_time;
	}
	

}
