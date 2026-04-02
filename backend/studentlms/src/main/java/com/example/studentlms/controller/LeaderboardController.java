package com.example.studentlms.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.studentlms.model.User;
import com.example.studentlms.repository.UserRepository;

@RestController
@RequestMapping("/leaderboard")
@CrossOrigin(origins = "http://localhost:3000")
public class LeaderboardController {
    @Autowired
private UserRepository repo;

@GetMapping
public List<User> getLeaderboard(){
return repo.findAll();
}

}
