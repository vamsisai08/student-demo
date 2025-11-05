package com.example.students.web;

import com.example.students.service.StudentService;
import com.example.students.web.dto.StudentRequest;
import com.example.students.web.dto.StudentResponse;

import java.net.URI;
import java.util.List;
import java.util.Objects;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponse> all() {
        return studentService.getAll();
    }

    @GetMapping("/{id}")
    public StudentResponse byId(@PathVariable @NonNull Long id) {
        return studentService.getById(id);
    }

    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody @NonNull StudentRequest request) {
        StudentResponse saved = studentService.create(request);
         Long id = Objects.requireNonNull(saved.id(), "Saved student must have an id");
        URI location = URI.create("/api/students/" + id);
        return ResponseEntity.created(Objects.requireNonNull(location)).body(saved);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable @NonNull Long id, @Valid @RequestBody @NonNull StudentRequest request) {
        return studentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
