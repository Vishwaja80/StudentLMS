package com.example.studentlms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.studentlms.repository.AssignmentRepository;
import com.example.studentlms.model.Assignment;
@RestController
@RequestMapping("/assignment")
@CrossOrigin(origins="http://localhost:3000")
public class AssignmentController {
    @Autowired
    private AssignmentRepository repo;
    
    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file){
    
    return "Assignment uploaded: "+file.getOriginalFilename();
    
    }
}
