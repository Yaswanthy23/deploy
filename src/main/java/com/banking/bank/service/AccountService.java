package com.banking.bank.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.DTO.AMessage;
import com.banking.bank.DTO.AccountRegister;
import com.banking.bank.DTO.AccountStatusChange;
import com.banking.bank.DTO.Accountget;
import com.banking.bank.DTO.Message;
import com.banking.bank.Enums.AccountStatus;
import com.banking.bank.Enums.AccountType;
import com.banking.bank.entity.Accounts;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.entity.Customers;
import com.banking.bank.entity.User;
import com.banking.bank.repository.AccountsRepository;
import com.banking.bank.repository.AuditLogRepository;
import com.banking.bank.repository.CustomersRepository;
import com.banking.bank.repository.UserRepository;

@Service
public class AccountService {

    @Autowired
    private AccountsRepository accountRepository;
    @Autowired
    private  CustomersRepository repo;
    @Autowired
	private AuditLogRepository auditrepo;
    @Autowired
	private UserRepository repo1;
    
    
    public List<Accountget> getAccountsByCustomer(int customerId) {
    	List<Accountget> list = new ArrayList<>();
       List<Accounts> acc=accountRepository.findByCustomerCustomerId(customerId);
       Accountget get=null;
       for(Accounts i:acc)
       {
    	   get=new Accountget(i.getAccountId(),i.getCustomer().getCustomerId(),null,null,i.getAccountType(),i.getStatus(),i.getOpeningDate(),i.getBalance());
    	   list.add(get);
       }
       return list;
    }

    public AMessage createAccount(AccountRegister account) {
        Optional<Customers> c = repo.findById(account.getCust_id());
        Optional<User> u = repo1.findById(account.getUseridchange());
        List<Accountget> list = getAccountsByCustomer(account.getCust_id());
        AMessage m=null;
        for(Accountget i:list)
        {
        	if(i.getType()==account.getAcc_type())
        	{
        		m= new AMessage(0,"Account existed");
        		return m;
        	}
        }
        
        if(c.isPresent() && u.isPresent())
        {
        	Accounts acc = new Accounts();
        	acc.setCustomer(c.get());
        	acc.setAccountType(account.getAcc_type());
        	acc.setBalance(0.0);
        	if(account.getAcc_type()==AccountType.FIXED_DEPOSIT)
        	{
        		acc.setInterestRate(7.2);	
        	}
        	else
        	{
        		acc.setInterestRate(0.0);
        	}
        	if(account.getAcc_type()==AccountType.SAVINGS)
        	{
        		acc.setMinBalance(500.0);
        	}
        	else if(account.getAcc_type()==AccountType.CURRENT)
        	{
        		acc.setMinBalance(1000.0);
        	}
        	else
        	{
        		acc.setMinBalance(0.0);
        	}
        	acc.setOpeningDate(LocalDateTime.now());
        	acc.setStatus(AccountStatus.ACTIVE);
        	accountRepository.save(acc);
        	AuditLog a = new AuditLog();
			a.setAction("CREATE");
			a.setUser(u.get());
			a.setModifiedBy(account.getUsername());
			a.setTableName("accounts");
			a.setRecordId(acc.getAccountId());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
			m= new AMessage(acc.getAccountId(),"Account created");
			return m;
        	
        }
        m= new AMessage(0,"Customer or User not found");
        return m;
        
    }
    public Message typechange(AccountStatusChange as)
    {
    	Message m =null;
    	Optional<Accounts> ac = accountRepository.findById(as.getAccount_id());
    	 Optional<User> u = repo1.findById(as.getUserid());
    	Accounts account=ac.get();
    	if(account.getBalance()==0.0)
    	{
    		account.setStatus(as.getType());
    		m=new Message("Account type changed!");
    		accountRepository.save(account);
    		AuditLog a = new AuditLog();
			a.setAction("MODIFY");
			a.setUser(u.get());
			a.setModifiedBy(as.getUsername());
			a.setTableName("accounts");
			a.setRecordId(account.getAccountId());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
    		return m;
    	}
    	m=new Message("Account balance must be 0!");
		return m;
    } 

//    public  Accounts updateAccount(long id, Accounts updated) {
//        return accountRepository.findById(id) .map(acc -> {
//            acc.setBalance(updated.getBalance());
//            acc.setStatus(updated.getStatus());
//            acc.setAccountType(updated.getAccountType());
//            return accountRepository.save(acc);
//        }).orElseThrow(() -> new RuntimeException("Account not found"));
//    }
}
