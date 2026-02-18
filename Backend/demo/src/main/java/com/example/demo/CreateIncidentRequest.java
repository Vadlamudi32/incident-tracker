package com.example.demo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public record CreateIncidentRequest(
    @NotBlank(message = "Title is required")
    String title,

    @NotBlank(message = "Service is required")
    String service,

    @NotNull(message = "Severity is required")
    Severity severity,

    String owner,
    String summary
    
){}
