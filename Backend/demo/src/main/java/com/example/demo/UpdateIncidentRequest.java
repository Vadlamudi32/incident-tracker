package com.example.demo;

public record UpdateIncidentRequest(
        Status status,
        String owner,
        String summary
) {}
