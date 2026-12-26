package com.amar.challenge.day19;

import jakarta.validation.constraints.*;

public record StudentRequest(
    @NotBlank(message = "Name is required") String name,
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email") String email,
    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18") Integer age
) {}
