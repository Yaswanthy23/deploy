package com.banking.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.bank.DTO.AMessage;
import com.banking.bank.DTO.AccountRegister;
import com.banking.bank.DTO.AccountStatusChange;
import com.banking.bank.DTO.Accountget;
import com.banking.bank.DTO.Message;
import com.banking.bank.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins ="http://localhost:4200")
public class AccountController {

    @Autowired
    private AccountService accountService;
    

    @GetMapping("/customerbyid/{customerId}")
    public List<Accountget> getAccountsByCustomer(@PathVariable int customerId) {
        return accountService.getAccountsByCustomer(customerId);
    }
    @PostMapping("/add")
    public AMessage createAccount(@RequestBody AccountRegister account) {
        return accountService.createAccount(account);
    }

//    @PutMapping("/updatebyid/{id}")
//    public Accounts updateAccount(@PathVariable int id, @RequestBody Accounts updated) {
//        return accountService.updateAccount(id, updated);
//    }
    @PutMapping("/updatetype")
    public Message change(@RequestBody AccountStatusChange a)
    {
    	return accountService.typechange(a);
    }
    
}
