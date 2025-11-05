package com.example.students.service;

import com.example.students.model.Student;
import com.example.students.repository.StudentRepository;
import com.example.students.web.dto.StudentRequest;
import com.example.students.web.dto.StudentResponse;

import java.util.List;
import java.util.Objects;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentEventPublisher eventPublisher;

    public StudentService(StudentRepository studentRepository, StudentEventPublisher eventPublisher) {
        this.studentRepository = studentRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream().map(this::toResponse).toList();
    }

    public StudentResponse getById(@NonNull Long id) {
        Objects.requireNonNull(id, "id must not be null");
        Student student = studentRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
        return toResponse(student);
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        studentRepository
            .findByEmail(request.email())
            .ifPresent(existing -> {
                throw new IllegalArgumentException("Email exists");
            });

        Student student = new Student();
        student.setName(request.name());
        student.setEmail(request.email());
        student.setYear(request.year());

        Student saved = studentRepository.save(student);
        
        // Publish event to Kafka
        String message = String.format("{\"action\":\"CREATED\",\"id\":%d,\"name\":\"%s\",\"email\":\"%s\"}", 
            saved.getId(), saved.getName(), saved.getEmail());
        eventPublisher.publish("student.events", String.valueOf(saved.getId()), message);
        
        return toResponse(saved);
    }

    @Transactional
    public StudentResponse update(@NonNull Long id, StudentRequest request) {
        Objects.requireNonNull(id, "id must not be null");
        Student student = studentRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));

        student.setName(request.name());
        student.setEmail(request.email());
        student.setYear(request.year());

        Student updated = studentRepository.save(student);
        
        // Publish event to Kafka
        String message = String.format("{\"action\":\"UPDATED\",\"id\":%d,\"name\":\"%s\",\"email\":\"%s\"}", 
            updated.getId(), updated.getName(), updated.getEmail());
        eventPublisher.publish("student.events", String.valueOf(updated.getId()), message);
        
        return toResponse(updated);
    }

    @Transactional
    public void delete(@NonNull Long id) {
        Objects.requireNonNull(id, "id must not be null");
        Student student = studentRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
        studentRepository.delete(Objects.requireNonNull(student));
        
        // Publish event to Kafka
        String message = String.format("{\"action\":\"DELETED\",\"id\":%d}", id);
        eventPublisher.publish("student.events", String.valueOf(id), message);
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
            student.getId(),
            student.getName(),
            student.getEmail(),
            student.getYear(),
            student.getCreatedAt()
        );
    }
}
