package com.banking.bank.DTO;

public class CustomerUpdate {
	private int userid;
	private String username;
	private int customer_id;
	private String address;
	private String state;
	private String city;
	private String postalcode;
	private boolean isverified;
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
	public int getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPostalcode() {
		return postalcode;
	}
	public void setPostalcode(String postalcode) {
		this.postalcode = postalcode;
	}
	public boolean isIsverified() {
		return isverified;
	}
	public void setIsverified(boolean isverified) {
		this.isverified = isverified;
	}
	public CustomerUpdate(int userid, String username, int customer_id, String address, String state, String city,
			String postalcode, boolean isverified) {
		this.userid = userid;
		this.username = username;
		this.customer_id = customer_id;
		this.address = address;
		this.state = state;
		this.city = city;
		this.postalcode = postalcode;
		this.isverified = isverified;
	}
	public CustomerUpdate() {
	}
	
	
	
	
	

}
