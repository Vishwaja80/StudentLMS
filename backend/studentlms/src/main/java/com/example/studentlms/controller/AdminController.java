package com.example.studentlms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import com.example.studentlms.model.User;
import com.example.studentlms.repository.UserRepository;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:3000")

public class AdminController {
@Autowired
private UserRepository repo;

@GetMapping("/users")
public List<User> getUsers(){
return repo.findAll();
}

@DeleteMapping("/delete/{id}")
public void deleteUser(@PathVariable Long id){
repo.deleteById(id);
}
}
