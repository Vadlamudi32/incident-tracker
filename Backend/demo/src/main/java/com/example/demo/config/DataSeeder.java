package com.example.demo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.IncidentRepository;
import com.example.demo.IncidentTrack;
import com.example.demo.Severity;
import com.example.demo.Status;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final IncidentRepository repository;

    @Override
    public void run(String... args) {

        if (repository.count() > 0) return;

        Random random = new Random();

        for (int i = 0; i < 200; i++) {

            IncidentTrack incident = IncidentTrack.builder()
                    .id(UUID.randomUUID().toString())
                    .title("Incident " + i)
                    .service("Service " + (i % 5))
                    .severity(Severity.values()[random.nextInt(4)])
                    .status(Status.OPEN)
                    .owner("Owner " + i)
                    .summary("Sample incident summary")
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            repository.save(incident);
        }

        System.out.println("Seeded 200 incidents.");
    }
}

