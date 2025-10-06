package com.banking.bank.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.DTO.GetAudit;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.repository.AuditLogRepository;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public List<GetAudit> getAllLogs() {
    	List<GetAudit> list = new ArrayList<>();
        List<AuditLog> l = auditLogRepository.findAll();
        GetAudit change;
        for(AuditLog i:l)
        {
        	change=new GetAudit();
        	change.setAction(i.getAction());
        	change.setDate(i.getTimestamp());
        	change.setLogid(i.getLogId());
        	change.setRecord_id(i.getRecordId());
        	change.setTable_name(i.getTableName());
        	change.setUser_id(i.getUser().getUserId());
        	list.add(change);
       
        }
        return list;
    }

    public AuditLog saveLog(AuditLog log) {
        return auditLogRepository.save(log);
    }
}

