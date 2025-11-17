
package com.example.tickets.controller;
import com.example.tickets.repo.TicketRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import java.util.stream.Collectors;
import java.util.List;
@RestController
@RequestMapping("/projects/{projectId}/tickets/export")
public class ExportController {

    private final TicketRepository repo;

    public ExportController(TicketRepository repo){
        this.repo = repo;
    }

    @GetMapping("/csv")
    public ResponseEntity<String> exportCsv(@PathVariable Long projectId){
        List<String> lines = repo.findAllByProjectId(projectId)
                .stream()
                .map(t -> String.join(",",
                        t.getId().toString(),
                        t.getTitle(),
                        t.getState() == null ? "" : t.getState().name()
                ))
                .collect(Collectors.toList());

        String csv = "id,title,state\n" + String.join("\n", lines);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "text/csv")
                .body(csv);
    }

    @GetMapping("/json")
    public ResponseEntity<List<?>> exportJson(@PathVariable Long projectId){
        return ResponseEntity.ok(repo.findAllByProjectId(projectId));
    }
}

