package com.studentmanagement.repository;

import com.studentmanagement.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, String> {
    // Basic CRUD operations provided by JpaRepository
}