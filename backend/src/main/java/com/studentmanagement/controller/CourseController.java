package com.studentmanagement.controller;

import com.studentmanagement.entity.CourseEntity;
import com.studentmanagement.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    // Get all courses
    @GetMapping
    public List<CourseEntity> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get course by code
    @GetMapping("/{code}")
    public ResponseEntity<CourseEntity> getCourseByCode(@PathVariable String code) {
        Optional<CourseEntity> course = courseRepository.findById(code);
        return course.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Create new course
    @PostMapping
    public ResponseEntity<CourseEntity> createCourse(@Valid @RequestBody CourseEntity course) {
        try {
            if (courseRepository.existsById(course.getCode())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            CourseEntity savedCourse = courseRepository.save(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Update course
    @PutMapping("/{code}")
    public ResponseEntity<CourseEntity> updateCourse(@PathVariable String code, @Valid @RequestBody CourseEntity courseDetails) {
        Optional<CourseEntity> optionalCourse = courseRepository.findById(code);
        if (optionalCourse.isPresent()) {
            CourseEntity course = optionalCourse.get();
            course.setName(courseDetails.getName());
            CourseEntity updatedCourse = courseRepository.save(course);
            return ResponseEntity.ok(updatedCourse);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete course
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String code) {
        if (courseRepository.existsById(code)) {
            courseRepository.deleteById(code);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}