package com.example.studentlms.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentlms.model.Grade;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface GradeRepository extends JpaRepository<Grade,Long> {
    @Query("SELECT g.studentId, SUM(g.marks) FROM Grade g GROUP BY g.studentId ORDER BY SUM(g.marks) DESC")
List<Object[]> leaderboard();
}
