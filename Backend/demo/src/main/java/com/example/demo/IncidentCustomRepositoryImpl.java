package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class IncidentCustomRepositoryImpl implements IncidentCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public Page<IncidentTrack> searchIncidents(
            String status,
            String severity,
            String service,
            String search,
            int page,
            int size,
            String sortField,
            String direction
    ) {

        List<Criteria> criteriaList = new ArrayList<>();

        if (status != null) {
            criteriaList.add(Criteria.where("status").is(status));
        }

        if (severity != null && !severity.isEmpty()) {
            criteriaList.add(Criteria.where("severity").is(severity));
        }

        if (service != null && !service.isEmpty()) {
            criteriaList.add(Criteria.where("service").is(service));
        }

        if (search != null && !search.isEmpty()) {
            criteriaList.add(new Criteria().orOperator(
                    Criteria.where("title").regex(search, "i"),
                    Criteria.where("summary").regex(search, "i")
            ));
        }

        Query query = new Query();

        if (!criteriaList.isEmpty()) {
            query.addCriteria(new Criteria().andOperator(
                    criteriaList.toArray(new Criteria[0])
            ));
        }

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        query.with(Sort.by(sortDirection, sortField));

        long total = mongoTemplate.count(query, IncidentTrack.class);

        query.skip((long) page * size);
        query.limit(size);

        List<IncidentTrack> incidents = mongoTemplate.find(query, IncidentTrack.class);

        return new PageImpl<>(incidents, PageRequest.of(page, size), total);
    }
    
}
