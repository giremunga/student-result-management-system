package com.studentmanagement.repository;

import com.studentmanagement.entity.MarkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarkRepository extends JpaRepository<MarkEntity, Long> {

    // Find marks by student ID
    List<MarkEntity> findByStudentId(String studentId);

    // Find marks by course code
    List<MarkEntity> findByCourseCode(String courseCode);

    // Find specific mark for student and course
    Optional<MarkEntity> findByStudentIdAndCourseCode(String studentId, String courseCode);

    // Custom query to get marks with student and course details
    @Query("SELECT m FROM MarkEntity m JOIN FETCH m.student JOIN FETCH m.course WHERE m.student.id = :studentId")
    List<MarkEntity> findByStudentIdWithDetails(@Param("studentId") String studentId);
}