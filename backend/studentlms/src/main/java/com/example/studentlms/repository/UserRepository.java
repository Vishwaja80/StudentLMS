package com.example.studentlms.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentlms.model.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
