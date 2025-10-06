package com.banking.bank.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.bank.DTO.Message;
import com.banking.bank.DTO.PasswordChange;
import com.banking.bank.DTO.UMessage;
import com.banking.bank.DTO.UserDelete;
import com.banking.bank.DTO.UserGet;
import com.banking.bank.DTO.UserRegister;
import com.banking.bank.DTO.UserUpdate;
import com.banking.bank.entity.AuditLog;
import com.banking.bank.entity.Roles;
import com.banking.bank.entity.User;
import com.banking.bank.repository.AuditLogRepository;
import com.banking.bank.repository.RolesRepository;
import com.banking.bank.repository.UserRepository;

@Service
public class UserService {
	@Autowired
    private  UserRepository repo;
	@Autowired
	private RolesRepository rolerepo;
	@Autowired
	private AuditLogRepository auditrepo;

    public UMessage save(UserRegister userdto) {
    	Optional<Roles> r =rolerepo.findById(userdto.getRole_id());
    	UMessage m = null;
    	if(r.isPresent())
    	{
    		User user = new User();
    		boolean emaile =repo.existsByEmail(userdto.getEmail());
    		boolean phonee =repo.existsByPhone(userdto.getPhone());
    		boolean username =repo.existsByUsername(userdto.getUsername());
    		if(emaile)
    		{
    			m= new UMessage(0,"Email existed");
    			return m;
    		}
    		if(phonee)
    		{
    			m= new UMessage(0,"Phone existed");
    			return m;
    		}
    		if(username)
    		{
    			m= new UMessage(0,"Username existed");
    			return m;
    		}
    		user.setUsername(userdto.getUsername());
    		user.setPassword(userdto.getPassword());
    		user.setRole(r.get());
    		user.setFirstName(userdto.getFirstname());
    		user.setLastName(userdto.getLastname());
    		user.setEmail(userdto.getEmail());
    		user.setPhone(userdto.getPhone());
    		user.setCreatedAt(LocalDateTime.now());
    		user.setLastLogin(null);
    		user.setIsActive(true);
   
    		Optional<User> u = repo.findById(userdto.getUseridwhomodify());
    		User us=null;
    		if(u.isPresent())
    		{
    			us=u.get();
    		}
    		else
    		{
    			m= new UMessage(0,"Not Registered");
    			return m;
    		}
    		repo.save(user);
    		AuditLog a = new AuditLog();
			a.setAction("CREATE");
			a.setUser(us);
			a.setModifiedBy(userdto.getModified_by());
			a.setTableName("users");
			a.setRecordId(user.getUserId());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
			m= new UMessage(user.getUserId(),"Registered");
    		return m;
    	}
    	m= new UMessage(0,"Not Registered");
    	return m;
        
    }
    public Message updatebyid(int id,UserUpdate user)
    {
    	Optional<User> u= repo.findById(id);
    	if(u.isPresent())
    	{
    		User obj=u.get();
    		boolean emaile =repo.existsByEmail(user.getEmail());
    		boolean phonee =repo.existsByPhone(user.getPhone());
    		if(emaile)
    		{
    			return new Message("Email existed");
    			
    		}
    		if(phonee)
    		{
    			return new Message("Phone number existed");
    			
    		}
    		obj.setEmail(user.getEmail());
    		obj.setPhone(user.getPhone());
    		obj.setFirstName(user.getFirstname());
    		obj.setLastName(user.getLastname());
    		
    		Optional<User> us = repo.findById(user.getUserid());
    		User change=null;
    		if(us.isPresent())
    		{
    			change=us.get();
    		}
    		else
    		{
    			return new Message("No user found");
    		}
    		repo.save(obj);
    		AuditLog a = new AuditLog();
			a.setAction("MODIFY");
			a.setUser(change);
			a.setModifiedBy(user.getModified_by());
			a.setTableName("users");
			a.setRecordId(obj.getUserId());
			a.setTimestamp(LocalDateTime.now());
			auditrepo.save(a);
    		return new Message("Updated succesfully");
    	}
    	return new Message("No User Found!");
    }
    public Optional<UserGet> findByUsername(String username) {
        Optional<User> u=repo.findByUsername(username);
        UserGet user=null;
        if(u.isPresent())
        {
        	User c=u.get();
        	user= new UserGet();
        	user.setStatus(c.getIsActive());
        	user.setCreated_at(c.getCreatedAt());
        	user.setUser_id(c.getUserId());
        	user.setEmail(c.getEmail());
        	user.setFirstname(c.getFirstName());
        	user.setLastname(c.getLastName());
        	user.setPhone(c.getPhone());
        	user.setUsername(c.getUsername());
        }
        return Optional.of(user);
    }
    public List<UserGet> findAll() {
        List<User> user =repo.findAll();
        List<UserGet> list= new ArrayList<>();
        for(User i:user)
        {
        UserGet userdto=new UserGet(i.getUserId(),i.getUsername(),i.getFirstName(),i.getLastName(),i.getEmail(),i.getPhone(),i.getIsActive(),i.getCreatedAt(),i.getRole().getRoleId());
        list.add(userdto);
        }
        return list;
      
    }

    public UserGet findById(int id) {
        Optional<User> user = repo.findById(id);
        UserGet userdto1=null;
        if(user.isPresent())
        {
        	User i=user.get();
        	userdto1=new UserGet(i.getUserId(),i.getUsername(),i.getFirstName(),i.getLastName(),i.getEmail(),i.getPhone(),i.getIsActive(),i.getCreatedAt(),i.getRole().getRoleId());
        }
        return userdto1;
    }
   

    public Message delete(UserDelete id) {
    	 Optional<User> user = repo.findById(id.getUser_id());
    	 Optional<User> admin=repo.findById(id.getUserIdwhochange());
    	 User admin1=admin.get();
         if(user.isPresent())
         {
        	 User u=user.get();
        	 u.setIsActive(false);
        	 repo.save(u);
        	 AuditLog a = new AuditLog();
 			a.setAction("DEACTIVATE");
 			a.setUser(admin1);
 			a.setModifiedBy(admin1.getUsername());
 			a.setTableName("users");
 			a.setRecordId(u.getUserId());
 			a.setTimestamp(LocalDateTime.now());
 			auditrepo.save(a);
        	 return new Message("User Deactivated!");
         }
         return new Message("User not Found");
    	
 
    }
    public Message activate(UserDelete id)
    {
    	Optional<User> user = repo.findById(id.getUser_id());
    	Optional<User> admin=repo.findById(id.getUserIdwhochange());
    	User admin1=admin.get();
    	if(user.isPresent()){
    		User u=user.get();
          	 u.setIsActive(true);
          	 repo.save(u);
          	AuditLog a = new AuditLog();
 			a.setAction("ACTIVATE");
 			a.setUser(admin1);
 			a.setModifiedBy(admin1.getUsername());
 			a.setTableName("users");
 			a.setRecordId(u.getUserId());
 			a.setTimestamp(LocalDateTime.now());
 			auditrepo.save(a);
        	 return new Message("User Activated!");
    	}
    	return new Message("User not Found");
    }
    public Optional<User> login(String username, String password,String name) {
    	System.out.println(username);
    	System.out.println(password);
    	System.out.println(name);
        Optional<User> userOpt = repo.findByUsername(username);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (password.equals(user.getPassword()) && user.getIsActive()){
            	
                user.setLastLogin(LocalDateTime.now());
                repo.save(user);
                return Optional.of(user);
            }
        
        
    }
        return Optional.empty();
}
    public Message password(PasswordChange p)
    {
    	Optional<User> user = repo.findById(p.getUserId());
    	if(user.isPresent())
    	{
    		User u =user.get();
    		if(u.getPassword().equals(p.getOldpassword()))
    		{
    			u.setPassword(p.getNewpassword());
    			repo.save(u);
    			AuditLog a = new AuditLog();
     			a.setAction("MODIFY");
     			a.setUser(u);
     			a.setModifiedBy(p.getUsername());
     			a.setTableName("users");
     			a.setRecordId(u.getUserId());
     			a.setTimestamp(LocalDateTime.now());
    			return new Message("Password Successfully changed");
    		}
    	}
    	return new Message("Old Password Not Matched");
    }
}
