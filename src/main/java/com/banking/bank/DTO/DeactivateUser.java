package com.banking.bank.DTO;

public class DeactivateUser {
	private int user_id;
	private String modified_by;
	private int useridwhochange;
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public int getUseridwhochange() {
		return useridwhochange;
	}
	public void setUseridwhochange(int useridwhochange) {
		this.useridwhochange = useridwhochange;
	}
	public DeactivateUser(int user_id, String modified_by, int useridwhochange) {
		this.user_id = user_id;
		this.modified_by = modified_by;
		this.useridwhochange = useridwhochange;
	}
	

}
