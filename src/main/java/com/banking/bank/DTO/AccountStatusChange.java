package com.banking.bank.DTO;

import com.banking.bank.Enums.AccountStatus;
import com.banking.bank.Enums.AccountType;

public class AccountStatusChange {
	private long account_id;
	private AccountStatus status;
	private int userid;
	private String username;
	public long getAccount_id() {
		return account_id;
	}
	public void setAccount_id(long account_id) {
		this.account_id = account_id;
	}
	public AccountStatus getType() {
		return status;
	}
	public void setType(AccountStatus type) {
		this.status = type;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public AccountStatusChange(long account_id, AccountStatus type, int userid, String username) {
		super();
		this.account_id = account_id;
		this.status = type;
		this.userid = userid;
		this.username = username;
	}
	

}
