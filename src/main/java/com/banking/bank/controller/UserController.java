package com.banking.bank.controller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.bank.DTO.LoginRequest;
import com.banking.bank.DTO.Message;
import com.banking.bank.DTO.PasswordChange;
import com.banking.bank.DTO.UMessage;
import com.banking.bank.DTO.UserDelete;
import com.banking.bank.DTO.UserGet;
import com.banking.bank.DTO.UserRegister;
import com.banking.bank.DTO.UserUpdate;
import com.banking.bank.entity.User;
import com.banking.bank.service.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins ="http://localhost:4200" )
public class UserController {
	@Autowired
    private  UserService service;

    @PostMapping("/register")
    public UMessage register(@RequestBody UserRegister user) {
        return service.save(user);
    }
    @GetMapping("/findall")
    public List<UserGet> getAllUsers() {
        return service.findAll();
    }

    @GetMapping("/findbyid/{id}")
    public UserGet getUser(@PathVariable int id) {
        return service.findById(id);
    }
    @GetMapping("/findallbyname/{name}")
    public Optional<UserGet> getUser(@PathVariable String name) {
        return service.findByUsername(name);
    }
  
    @PutMapping("/updatebyid/{id}")
    public Message update(@PathVariable int id, @RequestBody  UserUpdate user) {
        return service.updatebyid(id,user);
    }
    @PutMapping("/passwordchange")
    public Message passwordchange(@RequestBody PasswordChange p)
    {
    	return service.password(p);
    }
    
    @PostMapping("/deactivatebyid")
    public Message delete(@RequestBody UserDelete id) {
        return service.delete(id);
    }
    @PostMapping("/Activatebyid")
    public Message delete1(@RequestBody UserDelete id) {
        return service.activate(id);
    }
    @PostMapping("/login/")
    public Map<String, Object> login(@RequestBody LoginRequest loginData) {
        String username = loginData.getUsername();
        String password = loginData.getPassword();
        String role_name=loginData.getRole_name();

        Optional<User> userOpt = service.login(username, password,role_name);

        Map<String, Object> response = new HashMap<>();
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            response.put("status", "success");
            response.put("flag", 1);
            response.put("userId", user.getUserId());
            response.put("username", user.getUsername());
            response.put("role", user.getRole().getRoleName()); // assumes User has Role mapped
            response.put("lastLogin", user.getLastLogin());
        } 
        else {
        	response.put("flag", 0);
        		response.put("status", "error");
                response.put("message", "Invalid username or password!");		
        }
        System.out.println(response);
        return response;
    }
}
