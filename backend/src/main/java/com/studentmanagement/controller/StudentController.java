package com.studentmanagement.controller;

import com.studentmanagement.entity.StudentEntity;
import com.studentmanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAllWithMarks();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable String id) {
        Optional<StudentEntity> student = studentRepository.findById(id);
        if (student.isPresent()) {
            StudentEntity studentWithMarks = studentRepository.findByIdWithMarks(id);
            return ResponseEntity.ok(studentWithMarks);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Create new student
    @PostMapping
    public ResponseEntity<StudentEntity> createStudent(@Valid @RequestBody StudentEntity student) {
        try {
            if (studentRepository.existsById(student.getId())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            StudentEntity savedStudent = studentRepository.save(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentEntity> updateStudent(@PathVariable String id, @Valid @RequestBody StudentEntity studentDetails) {
        Optional<StudentEntity> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            StudentEntity student = optionalStudent.get();
            student.setName(studentDetails.getName());
            StudentEntity updatedStudent = studentRepository.save(student);
            return ResponseEntity.ok(updatedStudent);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}