package com.banking.bank.DTO;

public class Customerget {
	private int user_id;
	private int c_id;
	private String SSN;
	private String Firstname;
	private String Lastname;
	private String address;
	private String city;
	private String state;
	private String PostelCode;
	private boolean status;
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public int getC_id() {
		return c_id;
	}
	public void setC_id(int c_id) {
		this.c_id = c_id;
	}
	public String getSSN() {
		return SSN;
	}
	public void setSSN(String sSN) {
		SSN = sSN;
	}
	public String getFirstname() {
		return Firstname;
	}
	public void setFirstname(String firstname) {
		Firstname = firstname;
	}
	public String getLastname() {
		return Lastname;
	}
	public void setLastname(String lastname) {
		Lastname = lastname;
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
	public String getPostelCode() {
		return PostelCode;
	}
	public void setPostelCode(String postelCode) {
		PostelCode = postelCode;
	}
	public Customerget(int user_id, int c_id, String sSN, String firstname, String lastname, String address,
			String city, String state, String postelCode,boolean status) {
		this.user_id = user_id;
		this.c_id = c_id;
		SSN = sSN;
		Firstname = firstname;
		Lastname = lastname;
		this.address = address;
		this.city = city;
		this.state = state;
		PostelCode = postelCode;
		this.status = status;
	}
	public Customerget() {
	}
	
	
}