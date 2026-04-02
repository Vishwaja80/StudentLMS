package com.example.studentlms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.studentlms.model.User;
import com.example.studentlms.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    @Autowired
private UserService service;

@PostMapping("/register")
public User register(@RequestBody User user){
return service.register(user);
}

@PostMapping("/login")
public Object login(@RequestBody User user){

User dbUser = service.login(user.getEmail(), user.getPassword());

if(dbUser == null){
return "INVALID_LOGIN";
}

return dbUser;

}
}
