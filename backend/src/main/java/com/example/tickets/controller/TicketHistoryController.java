package com.example.tickets.controller;

import com.example.tickets.dto.TicketHistoryResponse;
import com.example.tickets.model.Ticket;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.security.SecurityUser;
import com.example.tickets.service.TicketHistoryService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SecurityRequirement(name = "BearerAuth")
@RestController
@RequestMapping("/tickets/{ticketId}/history")
public class TicketHistoryController {

    private final TicketRepository ticketRepo;
    private final TicketHistoryService historyService;

    public TicketHistoryController(TicketRepository ticketRepo, TicketHistoryService historyService) {
        this.ticketRepo = ticketRepo;
        this.historyService = historyService;
    }

    @GetMapping
    public List<TicketHistoryResponse> list(
            @PathVariable Long ticketId,
            @AuthenticationPrincipal SecurityUser currentUser
    ) {
        Ticket t = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        // Kontrola přístupu — pouze majitel projektu může vidět historii
        if (!t.getProject().getOwner().getId().equals(currentUser.getUser().getId())) {
            throw new RuntimeException("Forbidden");
        }

        return t.getHistory()
                .stream()
                .map(TicketHistoryResponse::fromEntity)
                .toList();
    }
}


