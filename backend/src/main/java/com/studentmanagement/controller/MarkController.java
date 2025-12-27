package com.studentmanagement.controller;

import com.studentmanagement.entity.MarkEntity;
import com.studentmanagement.entity.StudentEntity;
import com.studentmanagement.entity.CourseEntity;
import com.studentmanagement.repository.MarkRepository;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "http://localhost:3000")
public class MarkController {

    @Autowired
    private MarkRepository markRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Get all marks
    @GetMapping
    public List<MarkEntity> getAllMarks() {
        return markRepository.findAll();
    }

    // Get marks by student ID
    @GetMapping("/student/{studentId}")
    public List<MarkEntity> getMarksByStudent(@PathVariable String studentId) {
        return markRepository.findByStudentIdWithDetails(studentId);
    }

    // Get marks by course code
    @GetMapping("/course/{courseCode}")
    public List<MarkEntity> getMarksByCourse(@PathVariable String courseCode) {
        return markRepository.findByCourseCode(courseCode);
    }

    // Create new mark
    @PostMapping
    public ResponseEntity<MarkEntity> createMark(@Valid @RequestBody MarkRequest markRequest) {
        try {
            Optional<StudentEntity> studentOpt = studentRepository.findById(markRequest.getStudentId());
            Optional<CourseEntity> courseOpt = courseRepository.findById(markRequest.getCourseCode());

            if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }

            // Check if mark already exists
            Optional<MarkEntity> existingMark = markRepository.findByStudentIdAndCourseCode(
                markRequest.getStudentId(), markRequest.getCourseCode());
            if (existingMark.isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }

            MarkEntity mark = new MarkEntity();
            mark.setStudent(studentOpt.get());
            mark.setCourse(courseOpt.get());
            mark.setMark(markRequest.getMark());

            MarkEntity savedMark = markRepository.save(mark);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedMark);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Update mark
    @PutMapping("/{id}")
    public ResponseEntity<MarkEntity> updateMark(@PathVariable Long id, @Valid @RequestBody MarkRequest markRequest) {
        Optional<MarkEntity> optionalMark = markRepository.findById(id);
        if (optionalMark.isPresent()) {
            MarkEntity mark = optionalMark.get();
            mark.setMark(markRequest.getMark());
            MarkEntity updatedMark = markRepository.save(mark);
            return ResponseEntity.ok(updatedMark);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete mark
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMark(@PathVariable Long id) {
        if (markRepository.existsById(id)) {
            markRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DTO for mark requests
    public static class MarkRequest {
        private String studentId;
        private String courseCode;
        private Double mark;

        // Getters and setters
        public String getStudentId() { return studentId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }
        public String getCourseCode() { return courseCode; }
        public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
        public Double getMark() { return mark; }
        public void setMark(Double mark) { this.mark = mark; }
    }
}