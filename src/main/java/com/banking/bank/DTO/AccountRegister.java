package com.banking.bank.DTO;

import com.banking.bank.Enums.AccountType;

public class AccountRegister {
	private int cust_id;
	private AccountType acc_type;
	private int useridchange;
	private String username;
	public int getCust_id() {
		return cust_id;
	}
	public void setCust_id(int cust_id) {
		this.cust_id = cust_id;
	}
	public AccountType getAcc_type() {
		return acc_type;
	}
	public void setAcc_type(AccountType acc_type) {
		this.acc_type = acc_type;
	}
	public int getUseridchange() {
		return useridchange;
	}
	public void setUseridchange(int useridchange) {
		this.useridchange = useridchange;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public AccountRegister(int cust_id, AccountType acc_type, int useridchange, String username) {
		this.cust_id = cust_id;
		this.acc_type = acc_type;
		this.useridchange = useridchange;
		this.username = username;
	}
	public AccountRegister() {

	}
	
	
	

}
