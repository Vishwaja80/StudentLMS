package com.example.studentlms.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentlms.model.Assignment;
public interface AssignmentRepository extends JpaRepository<Assignment,Long>{

}
