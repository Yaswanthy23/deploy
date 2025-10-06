package com.banking.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.bank.DTO.Message;
import com.banking.bank.DTO.Transaction;
import com.banking.bank.DTO.Transactionget;
import com.banking.bank.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins ="http://localhost:4200")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/accountbyid/{accountId}")
    public List<Transactionget> getTransactions(@PathVariable Long accountId) {
        return transactionService.getTransactionsForAccount(accountId);
    }

    @PostMapping("/add")
    public Message createTransaction(@RequestBody Transaction tx) {
        return transactionService.saveTransaction(tx);
    }

}
