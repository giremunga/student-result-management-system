package com.studentmanagement.repository;

import com.studentmanagement.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, String> {

    // Custom query to get student with marks
    @Query("SELECT s FROM StudentEntity s LEFT JOIN FETCH s.marks WHERE s.id = :id")
    StudentEntity findByIdWithMarks(@Param("id") String id);

    // Custom query to get all students with marks
    @Query("SELECT DISTINCT s FROM StudentEntity s LEFT JOIN FETCH s.marks")
    List<StudentEntity> findAllWithMarks();
}