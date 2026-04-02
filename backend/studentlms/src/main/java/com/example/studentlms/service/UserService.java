package com.example.studentlms.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.studentlms.repository.UserRepository;
import com.example.studentlms.model.User;

@Service
public class UserService {
    
@Autowired
private UserRepository repo;

public User register(User user){
return repo.save(user);
}

public User login(String email,String password){

User user = repo.findByEmail(email);

if(user != null && user.getPassword().equals(password)){
return user;
}

return null;

}
}
