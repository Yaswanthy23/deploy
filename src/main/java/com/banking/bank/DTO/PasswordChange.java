package com.banking.bank.DTO;

public class PasswordChange {
	private int UserId;
	private String newpassword;
	private String oldpassword;
	private String username;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public int getUserId() {
		return UserId;
	}
	public void setUserId(int userId) {
		UserId = userId;
	}
	public String getNewpassword() {
		return newpassword;
	}
	public void setNewpassword(String newpassword) {
		this.newpassword = newpassword;
	}
	public String getOldpassword() {
		return oldpassword;
	}
	public void setOldpassword(String oldpassword) {
		this.oldpassword = oldpassword;
	}
	public PasswordChange(int userId,String Username, String newpassword, String oldpassword) {
		UserId = userId;
		this.username=Username;
		this.newpassword = newpassword;
		this.oldpassword = oldpassword;
	}
	
	

}
