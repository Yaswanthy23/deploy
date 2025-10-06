package com.banking.bank.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.DTO.Message;
import com.banking.bank.DTO.Transaction;
import com.banking.bank.DTO.Transactionget;
import com.banking.bank.Enums.AccountStatus;
import com.banking.bank.Enums.TransactionStatus;
import com.banking.bank.Enums.TransactionType;
import com.banking.bank.entity.Accounts;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.entity.Transactions;
import com.banking.bank.entity.User;
import com.banking.bank.repository.AccountsRepository;
import com.banking.bank.repository.AuditLogRepository;
import com.banking.bank.repository.TransactionsRepository;
import com.banking.bank.repository.UserRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionsRepository transactionRepository;
    @Autowired
    private AccountsRepository repo;
    @Autowired
	private UserRepository repo1;
    @Autowired
   	private AuditLogRepository auditrepo;
    public List<Transactionget> getTransactionsForAccount(Long accountId) {
    	List<Transactions> l = transactionRepository.findByFromAccountAccountIdOrToAccountAccountId(accountId, accountId);
    	List<Transactionget> list = new ArrayList<>(); 
    	Transactionget tra=null;
    	for(Transactions i:l)
    	{
    		tra = new Transactionget(i.getTransactionId(),-1,-1,i.getAmount(),i.getTransactionType(),i.getStatus(),i.getDescription(),i.getCreatedAt());
    		if(i.getFromAccount()!=null)
    		{
    			tra.setFrom_acc_id(i.getFromAccount().getAccountId());
    		}
    		if(i.getToAccount()!=null)
    		{
    			tra.setTo_acc_id(i.getToAccount().getAccountId());
    		}
    		list.add(tra);
    	}
    	return list;
    }

    public Message saveTransaction(Transaction tx) {
    	TransactionStatus st=null;
    	String message = null;
    	Accounts fromacc=null;
    	Accounts toacc=null;
    	Optional<User> user = repo1.findById(tx.getUser_id());
    	if(tx.getType()==TransactionType.TRANSFER)
		{
    	Optional<Accounts> to = repo.findById(tx.getToacc_id());
    	Optional<Accounts> from = repo.findById(tx.getFromacc_id());
    	if(from.isPresent() && to.isPresent())
    	{
    		fromacc=from.get();
    		toacc=to.get();
    		
    		if(fromacc.getStatus()==AccountStatus.ACTIVE && toacc.getStatus()==AccountStatus.ACTIVE )
    		{
    			if(tx.getAmount()<=50000.0)
    			{
	    			if(fromacc.getBalance()>=tx.getAmount())
	    			{
	    				st=TransactionStatus.COMPLETED;
	    				fromacc.setBalance(fromacc.getBalance()-tx.getAmount());
	    				toacc.setBalance(toacc.getBalance()+tx.getAmount());
	    				repo.save(fromacc);
	    				repo.save(toacc);
	    				message="Transaction successfuls!";
	    						
	    			}
	    			else
	    			{
	    				st=TransactionStatus.FAILED;
	    				message="Insufficient Balance!";
	    			}
	    				
    			}
    			else
    			{
    				st=TransactionStatus.FAILED;
    				message="Transaction Limit must be below 50000!";
    			}
    			
    		}
    		else
    		{
    			st=TransactionStatus.FAILED;
    			message="Both accounts must be active";
    		}
    	}
    	else
    	{
    		st=TransactionStatus.FAILED;
    		return new Message("Accounts not found Once check both accounts");
    	}
    	}
    	else if(tx.getType()==TransactionType.DEPOSIT)
    	{
    		Optional<Accounts> to = repo.findById(tx.getToacc_id());
    		if(to.isPresent())
    		{
    			toacc=to.get();
    			if(toacc.getStatus()==AccountStatus.ACTIVE)
    			{
    			toacc.setBalance(toacc.getBalance()+tx.getAmount());
    			repo.save(toacc);
    			message="Amount Deposited";
    			st=TransactionStatus.COMPLETED;
    			}
    			else
    			{
    				st=TransactionStatus.FAILED;
    				message="Account is not in Active";
    			}
    		}
    		else
    		{
    			st=TransactionStatus.FAILED;
    			message="Account is not found!";
    		}
    		
    		
    	}
    	else if(tx.getType()==TransactionType.WITHDRAWAL)
    	{
    		Optional<Accounts> from = repo.findById(tx.getFromacc_id());
    		if(from.isPresent())
    		{
    			fromacc=from.get();
    			if(fromacc.getStatus()==AccountStatus.ACTIVE)
    			{
    				if(fromacc.getBalance()>=tx.getAmount())
    				{
    					fromacc.setBalance(fromacc.getBalance()-tx.getAmount());
    					repo.save(fromacc);
    					message="Amount WithDrawed";
    	    			st=TransactionStatus.COMPLETED;
    					
    				}
    				else
    				{
    					st=TransactionStatus.FAILED;
	    				message="Insufficient Balance!";
    				}
    			}
    			else
    			{
    				st=TransactionStatus.FAILED;
    				message="Account is not in Active";
    			}
    			
    			}
    		else
    		{
    			st=TransactionStatus.FAILED;
    			message="Account is not found!";
    		}
    		
    	}
    	Transactions trans= new Transactions();
    	trans.setAmount(tx.getAmount());
    	trans.setCreatedAt(LocalDateTime.now());
    	trans.setDescription(message);
    	trans.setFromAccount(fromacc);
    	trans.setToAccount(toacc);
    	trans.setInitiatedBy(user.get());
    	trans.setStatus(st);
    	trans.setTransactionType(tx.getType());
    	transactionRepository.save(trans);
    	AuditLog a = new AuditLog();
		a.setAction("CREATE");
		a.setUser(user.get());
		a.setModifiedBy(tx.getUsername());
		a.setTableName("transactions");
		a.setRecordId(trans.getTransactionId());
		a.setTimestamp(LocalDateTime.now());
		auditrepo.save(a);
    	
    	return new Message(message);   
    }
    
    
}
