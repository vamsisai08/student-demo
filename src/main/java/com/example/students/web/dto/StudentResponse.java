package com.example.students.web.dto;

import java.time.Instant;

public record StudentResponse(Long id, String name, String email, Integer year, Instant createdAt) {
}
