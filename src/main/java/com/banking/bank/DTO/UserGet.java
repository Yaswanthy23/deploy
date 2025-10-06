package com.banking.bank.DTO;

import java.time.LocalDateTime;

public class UserGet {
	private int user_id;
	private String username;
	private String firstname;
	private String lastname;
	private String email;
	private String phone;
	private int role_id;
	private LocalDateTime created_at;
	private boolean status;
	public UserGet(int user_id, String username, String firstname, String lastname, String email, String phone,
			boolean name,LocalDateTime created_at,int role_id) {
		this.status=name;
		this.user_id = user_id;
		this.username = username;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
		this.phone = phone;
		this.created_at = created_at;
		this.role_id=role_id;
		}
	
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	public boolean getStatus() {
		return status;
	}

	public int getRole_id() {
		return role_id;
	}

	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public void setStatus(Boolean boolean1) {
		this.status = boolean1;
	}

	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
	public LocalDateTime getCreated_at() {
		return created_at;
	}
	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}

	public UserGet() {
	}
	

	
	
}

