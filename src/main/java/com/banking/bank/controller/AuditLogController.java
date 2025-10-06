package com.banking.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.bank.DTO.GetAudit;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.service.AuditLogService;

@RestController
@RequestMapping("/api/auditlogs")
@CrossOrigin(origins ="http://localhost:4200")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @GetMapping("/getall_logs")
    public List<GetAudit> getAllLogs() {
        return auditLogService.getAllLogs();
    }
}
