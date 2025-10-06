package com.banking.bank.DTO;

public class CMessage {
	private int cust_id;
	private String message;
	public int getCust_id() {
		return cust_id;
	}
	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public CMessage(int cust_id, String message) {
		super();
		this.cust_id = cust_id;
		this.message = message;
	}
	

}
