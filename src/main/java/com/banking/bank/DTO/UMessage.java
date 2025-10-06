package com.banking.bank.DTO;

public class UMessage {
	private int user_id;
	private String message;
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public UMessage(int user_id, String message) {
		super();
		this.user_id = user_id;
		this.message = message;
	}
	

}
