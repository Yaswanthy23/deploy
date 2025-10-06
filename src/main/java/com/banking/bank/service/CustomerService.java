package com.banking.bank.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.DTO.CMessage;
import com.banking.bank.DTO.CheckCustomer;
import com.banking.bank.DTO.CustomerRegister;
import com.banking.bank.DTO.CustomerUpdate;
import com.banking.bank.DTO.Customerget;
import com.banking.bank.DTO.Message;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.entity.Customers;
import com.banking.bank.entity.User;
import com.banking.bank.repository.AuditLogRepository;
import com.banking.bank.repository.CustomersRepository;
import com.banking.bank.repository.UserRepository;

@Service
public class CustomerService {
	@Autowired
    private  CustomersRepository repo;
	@Autowired
	private UserRepository repo1;
	@Autowired
	private AuditLogRepository auditrepo;

    public CMessage save(CustomerRegister customer) {
    	Optional<User> user = repo1.findById(customer.getUserid());
    	Optional<User> change = repo1.findById(customer.getUserIdchange());
    	if(user.isPresent())
    	{
    		User u=user.get();
    		boolean ssncheck=repo.existsBySsn(customer.getSSN());
    		if(ssncheck)
    		{
    			return new CMessage(0,"SSN already existed!");
    		}
    		Customers c = new Customers();
    		c.setUser(u);
    		c.setSsn(customer.getSSN());
    		c.setAddress(customer.getAddress());
    		c.setCity(customer.getCity());
    		c.setState(customer.getState());
    		c.setPostalCode(customer.getCode());
    		c.setIsVerified(true);
    		repo.save(c);
    		AuditLog a = new AuditLog();
			a.setAction("CREATE");
			User us =change.get();
			a.setUser(us);
			a.setModifiedBy(customer.getModified_by());
			a.setTableName("customers");
			a.setRecordId(c.getCustomerId());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
    		return new CMessage(c.getCustomerId(),"Customer Saved!");
    	}
        return new CMessage(0,"Customer Not  Saved(User Id not Found)! ");
    }
    public CheckCustomer checkcust(int id)
    {
    	List<Customers> c=repo.findAll();
    	for(Customers i:c)
    	{
    		if(i.getUser().getUserId()==id)
    		{
    			return new CheckCustomer(i.getCustomerId());
    		}
    	}
    	return new CheckCustomer(0);
    	
    		
    }
    public List<Customerget> findAll() {
        List<Customers> c=repo.findAll();
        List<Customerget> list = new ArrayList<>();
        Customerget cg=null;
        for(Customers i:c)
        {
        	cg=new Customerget(i.getUser().getUserId(),i.getCustomerId(),i.getSsn(),i.getUser().getFirstName(),i.getUser().getLastName(),i.getAddress(),i.getCity(),i.getState(),i.getPostalCode(),i.getUser().getIsActive());
        	list.add(cg);
        	
        }
        return list;
    }

    public Customerget findById(int id) {
    	Optional<Customers> customer = repo.findById(id);
    	Customerget get=null;
    	
    	if(customer.isPresent())
    	{
    		Customers cust=customer.get();
    		get =new Customerget();
    		get.setC_id(cust.getCustomerId());
    		get.setAddress(cust.getAddress());
    		get.setCity(cust.getCity());
    		get.setPostelCode(cust.getPostalCode());
    		get.setSSN(cust.getSsn());
    		get.setState(cust.getState());
    		get.setUser_id(cust.getUser().getUserId());
    		get.setFirstname(cust.getUser().getFirstName());
    		get.setLastname(cust.getUser().getLastName());
    	}
        return get;
    }
    public Message customerupdate(CustomerUpdate cu)
    {
    	Optional<Customers> customer = repo.findById(cu.getCustomer_id());
    	Optional<User> user =repo1.findById(cu.getUserid());
    	if(customer.isPresent() && user.isPresent())
    	{
    		Customers c = customer.get();
    		c.setAddress(cu.getAddress());
    		c.setCity(cu.getCity());
    		c.setIsVerified(cu.isIsverified());
    		c.setPostalCode(cu.getPostalcode());
    		c.setState(cu.getState());
    		repo.save(c);
    		AuditLog a = new AuditLog();
			a.setAction("MODIFY");
			User u =user.get();
			a.setUser(u);
			a.setModifiedBy(cu.getUsername());
			a.setTableName("customers");
			a.setRecordId(cu.getCustomer_id());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
			return new Message( "Customer updated");
    		
    	}
    	return new Message( "Customer or User not found");
    }
    public Customerget findByname(String ssn)
    {
    	Optional<Customers> c =repo.findBySsn(ssn);
    	Customerget cg=null;
    	if(c.isPresent())
    	{
    		Customers cust=c.get();
    		cg=new Customerget();
    		cg.setAddress(cust.getAddress());
    		cg.setC_id(cust.getCustomerId());
    		cg.setCity(cust.getCity());
    		cg.setFirstname(cust.getUser().getFirstName());
    		cg.setLastname(cust.getUser().getLastName());
    		cg.setPostelCode(cust.getPostalCode());
    		cg.setSSN(cust.getSsn());
    		cg.setState(cust.getState());
    		cg.setUser_id(cust.getUser().getUserId());
    	}
    	return cg;
    }
    

//    public void delete(int id) {
//        repo.deleteById(id);
//    }
}
