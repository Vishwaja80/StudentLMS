package com.example.studentlms.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.studentlms.repository.AttendanceRepository;
import com.example.studentlms.model.Attendance;
import java.util.List;

@RestController
@RequestMapping("/faculty/attendance")
@CrossOrigin(origins = "http://localhost:3000")
public class AttendenceController {
    @Autowired
private AttendanceRepository repo;

@PostMapping("/mark")
public Attendance mark(@RequestBody Attendance a){
return repo.save(a);
}

@GetMapping("/all")
public List<Attendance> all(){
return repo.findAll();
}
}
