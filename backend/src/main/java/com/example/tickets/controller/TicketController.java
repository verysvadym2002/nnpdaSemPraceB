package com.example.tickets.controller;

import com.example.tickets.dto.CreateTicketRequest;
import com.example.tickets.dto.TicketResponse;
import com.example.tickets.dto.UpdateTicketRequest;
import com.example.tickets.model.Project;
import com.example.tickets.model.Ticket;
import com.example.tickets.model.User;
import com.example.tickets.security.SecurityUser;
import com.example.tickets.service.TicketService;
import com.example.tickets.repo.ProjectRepository;
import com.example.tickets.repo.UserRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects/{projectId}/tickets")
@SecurityRequirement(name = "BearerAuth")
public class TicketController {

    private final TicketService ticketService;
    private final UserRepository userRepo;
    private final ProjectRepository projectRepo;

    public TicketController(TicketService ticketService, UserRepository userRepo, ProjectRepository projectRepo){
        this.ticketService = ticketService;
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
    }

    @PostMapping
    public TicketResponse create(@PathVariable Long projectId,
                                 @Valid @RequestBody CreateTicketRequest req,
                                 @AuthenticationPrincipal SecurityUser current){
        // check ownership of project
        Project project = projectRepo.findById(projectId).orElseThrow();
        if (!project.getOwner().getId().equals(current.getUser().getId())) throw new RuntimeException("Forbidden");
        Ticket t = new Ticket();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setType(req.getType());
        t.setPriority(req.getPriority());
        if (req.getAssigneeId()!=null){
            User assignee = userRepo.findById(req.getAssigneeId()).orElseThrow();
            t.setAssignee(assignee);
        }
        Ticket saved = ticketService.create(projectId, t);
        return TicketResponse.fromEntity(saved);
    }

    @GetMapping
    public List<TicketResponse> list(@PathVariable Long projectId,
                                     @AuthenticationPrincipal SecurityUser current){
        Project project = projectRepo.findById(projectId).orElseThrow();
        if (!project.getOwner().getId().equals(current.getUser().getId())) throw new RuntimeException("Forbidden");
        return ticketService.list(projectId).stream().map(TicketResponse::fromEntity).toList();
    }

    @GetMapping("/{ticketId}")
    public TicketResponse get(@PathVariable Long projectId, @PathVariable Long ticketId,
                              @AuthenticationPrincipal SecurityUser current){
        Ticket t = ticketService.get(projectId, ticketId);
        if (!t.getProject().getOwner().getId().equals(current.getUser().getId())) throw new RuntimeException("Forbidden");
        return TicketResponse.fromEntity(t);
    }

    @PutMapping("/{ticketId}")
    public TicketResponse update(@PathVariable Long projectId, @PathVariable Long ticketId,
                                 @RequestBody UpdateTicketRequest req,
                                 @AuthenticationPrincipal SecurityUser current){
        Ticket t = ticketService.get(projectId, ticketId);
        if (!t.getProject().getOwner().getId().equals(current.getUser().getId())) throw new RuntimeException("Forbidden");
        // map UpdateTicketRequest -> Ticket
        Ticket upd = new Ticket();
        upd.setTitle(req.getTitle());
        upd.setDescription(req.getDescription());
        upd.setType(req.getType());
        upd.setPriority(req.getPriority());
        upd.setState(req.getState());
        if (req.getAssigneeId()!=null) upd.setAssignee(userRepo.findById(req.getAssigneeId()).orElseThrow());
        Ticket saved = ticketService.update(projectId, ticketId, upd);
        return TicketResponse.fromEntity(saved);
    }

    @DeleteMapping("/{ticketId}")
    public void delete(@PathVariable Long projectId, @PathVariable Long ticketId,
                       @AuthenticationPrincipal SecurityUser current){
        Ticket t = ticketService.get(projectId, ticketId);
        if (!t.getProject().getOwner().getId().equals(current.getUser().getId())) throw new RuntimeException("Forbidden");
        ticketService.delete(projectId, ticketId);
    }
}



