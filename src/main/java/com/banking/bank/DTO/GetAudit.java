package com.banking.bank.DTO;

import java.time.LocalDateTime;

public class GetAudit {
	private long logid;
	private int modified_user_id;
	private String action;
	private String table_name;
	private int record_id;
	private LocalDateTime date;
	public long getLogid() {
		return logid;
	}
	public void setLogid(long logid) {
		this.logid = logid;
	}
	public int getUser_id() {
		return modified_user_id;
	}
	public void setUser_id(int user_id) {
		this.modified_user_id = user_id;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getTable_name() {
		return table_name;
	}
	public void setTable_name(String table_name) {
		this.table_name = table_name;
	}
	public int getRecord_id() {
		return record_id;
	}
	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	

}
