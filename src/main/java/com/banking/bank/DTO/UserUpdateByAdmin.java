package com.banking.bank.DTO;

public class UserUpdateByAdmin {
	private String firstname;
	private String lastname;
	private String email;
	private String phone;
	private int userid;
	private String modified_by;
	private int useridchange;
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public int getUseridchange() {
		return useridchange;
	}
	public void setUseridchange(int useridchange) {
		this.useridchange = useridchange;
	}
	public UserUpdateByAdmin(String firstname, String lastname, String email, String phone, int userid,
			String modified_by, int useridchange) {
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.phone = phone;
		this.userid = userid;
		this.modified_by = modified_by;
		this.useridchange = useridchange;
	}
	
}
