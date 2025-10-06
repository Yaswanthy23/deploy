package com.banking.bank.DTO;

public class CustomerRegister {
	private int userid;
	private String SSN;
	private String address;
	private String city;
	private String state;
	private String code;
	private int userIdchange;
	private String modified_by;
	

	public CustomerRegister(int userid, String sSN, String address, String city, String state, String code,
			int userIdchange, String modified_by) {
		super();
		this.userid = userid;
		SSN = sSN;
		this.address = address;
		this.city = city;
		this.state = state;
		this.code = code;
		this.userIdchange = userIdchange;
		this.modified_by = modified_by;
	}
	public int getUserIdchange() {
		return userIdchange;
	}
	public void setUserIdchange(int userIdchange) {
		this.userIdchange = userIdchange;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getSSN() {
		return SSN;
	}
	public void setSSN(String sSN) {
		SSN = sSN;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	public CustomerRegister() {
	}
	
	

}
