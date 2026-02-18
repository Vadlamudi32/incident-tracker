package com.example.demo;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentTrackController {
    private final IncidentService IncidentService;

    @PostMapping("/create")
    public IncidentResponse create(@Valid @RequestBody CreateIncidentRequest request) {
        return IncidentService.createIncident(request);
    }

   @GetMapping("/{id}")
    public IncidentResponse getById(@PathVariable String id) {
        return IncidentService.getById(id);
    }

   @GetMapping("/all")
   public Page<IncidentResponse> getAllIncidents(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String severity,
        @RequestParam(required = false) String service,
        @RequestParam(required = false) String search,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "createdAt") String sort,
        @RequestParam(defaultValue = "desc") String direction
    ) {
        return IncidentService.getIncidents(
                status, severity, service, search,
                page, size, sort, direction
        );
    }
    
}
