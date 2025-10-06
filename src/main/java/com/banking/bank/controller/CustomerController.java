package com.banking.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.bank.DTO.CMessage;
import com.banking.bank.DTO.CheckCustomer;
import com.banking.bank.DTO.CustomerRegister;
import com.banking.bank.DTO.CustomerUpdate;
import com.banking.bank.DTO.Customerget;
import com.banking.bank.DTO.Message;
import com.banking.bank.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins ="http://localhost:4200")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }
    @GetMapping("/checkCustomer/{id}")
    public CheckCustomer check(@PathVariable int id)
    {
    		return service.checkcust(id);
    }
    @GetMapping("/findall")
    public List<Customerget> getAllCustomers() {
        return service.findAll();
    }

    @GetMapping("/findbyid/{id}")
    public Customerget getCustomer(@PathVariable int id) {
        return service.findById(id);
    }
    @GetMapping("/findbySSN/{ssn}")
    public Customerget findname(@PathVariable String ssn) {
        return service.findByname(ssn);
    }

    @PostMapping("/add")
    public CMessage create(@RequestBody CustomerRegister customer) {
        return service.save(customer);
    }

    @PutMapping("/updatebyid")
    public Message update(@RequestBody CustomerUpdate cust)
    {
    	return service.customerupdate(cust);
    }
    

//    @DeleteMapping("/deletebyid/{id}")
//    public void delete(@PathVariable int id) {
//        service.delete(id);
//    }
}
