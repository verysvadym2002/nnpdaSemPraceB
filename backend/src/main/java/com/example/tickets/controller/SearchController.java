package com.example.tickets.controller;

import com.example.tickets.es.TicketDocument;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@CrossOrigin
public class SearchController {

    private final ElasticsearchOperations ops;

    public SearchController(ElasticsearchOperations ops) {
        this.ops = ops;
    }

    @GetMapping(value = "/tickets", produces = "application/json")
    public List<TicketDocument> search(@RequestParam String q) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(qb -> qb
                        .multiMatch(m -> m
                                .query(q)
                                .fields("title^2", "description", "state", "priority", "type")
                        )
                )
                .build();

        SearchHits<TicketDocument> hits = ops.search(query, TicketDocument.class);

        return hits.stream()
                .map(SearchHit::getContent)
                .toList();
    }
}






