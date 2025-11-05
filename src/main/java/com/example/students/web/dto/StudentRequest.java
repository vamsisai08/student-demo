package com.example.students.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record StudentRequest(
    @NotBlank String name,
    @Email @NotBlank String email,
    @Min(1) @Max(5) Integer year
) {}
