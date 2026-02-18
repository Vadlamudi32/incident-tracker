package com.example.demo;

import java.time.LocalDateTime;

public record IncidentResponse(
        String id,
        String title,
        String service,
        String severity,
        String status,
        String owner,
        String summary,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static IncidentResponse from(IncidentTrack incident) {
        return new IncidentResponse(
                incident.getId(),
                incident.getTitle(),
                incident.getService(),
                incident.getSeverity().name(),
                incident.getStatus().name(),
                incident.getOwner(),
                incident.getSummary(),
                incident.getCreatedAt(),
                incident.getUpdatedAt()
        );
    }
}
