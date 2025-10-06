package com.banking.bank.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")

public class AuditLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long logId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false, length = 50)
	private String action;   

	@Column(name = "table_name", nullable = false, length = 50)
	private String tableName;

	@Column(name = "record_id", nullable = false)
	private Integer recordId;

	@Column(name = "modified_by", length = 45)
	private String modifiedBy;



	@Column(name = "timestamp")
	private LocalDateTime timestamp = LocalDateTime.now();

	public Long getLogId() {
		return logId;
	}

	public void setLogId(Long logId) {
		this.logId = logId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public Integer getRecordId() {
		return recordId;
	}

	public void setRecordId(Integer recordId) {
		this.recordId = recordId;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}


	public AuditLog(Long logId, User user, String action, String tableName, Integer recordId, String modifiedBy,
			LocalDateTime timestamp) {

		this.logId = logId;
		this.user = user;
		this.action = action;
		this.tableName = tableName;
		this.recordId = recordId;
		this.modifiedBy = modifiedBy;
		this.timestamp = timestamp;
	}

	public AuditLog() {
	}


}
