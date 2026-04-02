package com.example.studentlms.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentlms.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}
