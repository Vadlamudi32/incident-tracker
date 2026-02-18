package com.example.demo;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "incidents")
public class IncidentTrack {
     @Id
    private String id;

    private String title;
    private String service;
    private Severity severity;
    private Status status;
    private String owner;
    private String summary;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


  public static IncidentTrack createNew(String title, String service, Severity severity, String owner, String summary) {
        return IncidentTrack.builder()
                .id(UUID.randomUUID().toString())
                .title(title)
                .service(service)
                .severity(severity)
                .status(Status.OPEN)
                .owner(owner)
                .summary(summary)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

}
