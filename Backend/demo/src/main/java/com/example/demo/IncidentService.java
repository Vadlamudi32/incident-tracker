package com.example.demo;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IncidentService {
    private final IncidentRepository repository;

    public IncidentResponse createIncident(CreateIncidentRequest request) {
        IncidentTrack incident = IncidentTrack.createNew(
                request.title(),
                request.service(),
                request.severity(),
                request.owner(),
                request.summary()
        );

        IncidentTrack saved = repository.save(incident);

        return IncidentResponse.from(saved);
    }
    public IncidentResponse getById(String id) {
    IncidentTrack incident = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Incident not found"));

    return IncidentResponse.from(incident);
}
    public Page<IncidentResponse> getIncidents(
        String status,
        String severity,
        String service,
        String search,
        int page,
        int size,
        String sort,
        String direction
    ) {
        Page<IncidentTrack> result = repository.searchIncidents(
                status, severity, service, search,
                page, size, sort, direction
        );

        return result.map(IncidentResponse::from);
    }

    public IncidentResponse updateIncident(String id, UpdateIncidentRequest request) {

        IncidentTrack incident = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));

        if (request.status() != null) {
            incident.setStatus(request.status());
        }

        if (request.owner() != null) {
            incident.setOwner(request.owner());
        }

        if (request.summary() != null) {
            incident.setSummary(request.summary());
        }

        incident.setUpdatedAt(java.time.LocalDateTime.now());

        IncidentTrack saved = repository.save(incident);

        return IncidentResponse.from(saved);
    }

    
}
