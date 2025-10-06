package com.banking.bank.DTO;

public class UserRegister {
	private String username;
	private String password;
	private String firstname;
	private String lastname;
	private String email;
	private String phone;
	private int role_id;
	private int Useridwhomodify;
	private String modified_by;
	public String getUsername() {
		return username;
	}
	public UserRegister(String username, String password, String firstname, String lastname, String email, String phone,
			int role_id, int useridwhomodify, String modified_by) {
		super();
		this.username = username;
		this.password = password;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.phone = phone;
		this.role_id = role_id;
		Useridwhomodify = useridwhomodify;
		this.modified_by = modified_by;
	}
	public int getUseridwhomodify() {
		return Useridwhomodify;
	}
	public void setUseridwhomodify(int useridwhomodify) {
		Useridwhomodify = useridwhomodify;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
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
	public int getRole_id() {
		return role_id;
	}
	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}
	public UserRegister() {
	}
	
	
}
