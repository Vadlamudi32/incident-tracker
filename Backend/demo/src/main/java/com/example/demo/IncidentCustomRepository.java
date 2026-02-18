package com.example.demo;

import org.springframework.data.domain.Page;

public interface IncidentCustomRepository {
    Page<IncidentTrack> searchIncidents(
            String status,
            String severity,
            String service,
            String search,
            int page,
            int size,
            String sortField,
            String direction
    );
    
}
