package com.banking.bank.DTO;

public class AMessage {
	private long acc_id;
	private String message;
	public long getAcc_id() {
		return acc_id;
	}
	public void setAcc_id(long acc_id) {
		this.acc_id = acc_id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public AMessage(long acc_id, String message) {
		this.acc_id = acc_id;
		this.message = message;
	}
	
	

}
