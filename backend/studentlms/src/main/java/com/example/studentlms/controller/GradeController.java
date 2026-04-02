package com.example.studentlms.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.studentlms.repository.GradeRepository;
import com.example.studentlms.model.Grade;
import java.util.List;

@RestController
@RequestMapping("/faculty/grades")
@CrossOrigin(origins = "http://localhost:3000")
public class GradeController {
    @Autowired
private GradeRepository repo;

@GetMapping("/all")
public List<Grade> getGrades(){
return repo.findAll();
}

@PostMapping("/add")
public Grade add(@RequestBody Grade g){
return repo.save(g);
}
}
