package com.example.tickets.service;

import com.example.tickets.model.Project;
import com.example.tickets.model.Ticket;
import com.example.tickets.model.User;
import com.example.tickets.repo.ProjectRepository;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class TicketService {

    private final TicketRepository ticketRepo;
    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;
    private final TicketHistoryService historyService;

    public TicketService(TicketRepository ticketRepo,
                         ProjectRepository projectRepo,
                         UserRepository userRepo,
                         TicketHistoryService historyService) {
        this.ticketRepo = ticketRepo;
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
        this.historyService = historyService;
    }

    // TODO: Implementuj skutečného přihlášeného uživatele
    private User currentUser() {
        return userRepo.findAll().stream().findFirst().orElseThrow();
    }

    public Ticket create(Long projectId, Ticket t) {
        Project p = projectRepo.findById(projectId).orElseThrow();
        t.setProject(p);
        t.setUpdatedAt(Instant.now());
        return ticketRepo.save(t);
    }

    public List<Ticket> list(Long projectId) {
        Project p = projectRepo.findById(projectId).orElseThrow();
        return ticketRepo.findAllByProject(p);
    }

    public Ticket get(Long projectId, Long ticketId) {
        Project p = projectRepo.findById(projectId).orElseThrow();
        return ticketRepo.findByIdAndProject(ticketId, p).orElseThrow();
    }

    public Ticket update(Long projectId, Long ticketId, Ticket req) {

        Ticket t = get(projectId, ticketId);

        // title
        if (req.getTitle() != null && !req.getTitle().equals(t.getTitle())) {
            historyService.saveChange(t, currentUser(), "title",
                    t.getTitle(), req.getTitle());
            t.setTitle(req.getTitle());
        }

        // description
        if (req.getDescription() != null && !req.getDescription().equals(t.getDescription())) {
            historyService.saveChange(t, currentUser(), "description",
                    t.getDescription(), req.getDescription());
            t.setDescription(req.getDescription());
        }

        // state (ENUM)
        if (req.getState() != null && !req.getState().equals(t.getState())) {
            historyService.saveChange(t, currentUser(), "state",
                    t.getState().name(),
                    req.getState().name());
            t.setState(req.getState());
        }

        // priority (ENUM)
        if (req.getPriority() != null && !req.getPriority().equals(t.getPriority())) {
            historyService.saveChange(t, currentUser(), "priority",
                    t.getPriority().name(),
                    req.getPriority().name());
            t.setPriority(req.getPriority());
        }

        // assignee
        if (req.getAssignee() != null &&
                (t.getAssignee() == null ||
                        !req.getAssignee().getId().equals(t.getAssignee().getId()))) {

            String oldValue = (t.getAssignee() != null)
                    ? t.getAssignee().getUsername() : "none";

            String newValue = req.getAssignee().getUsername();

            historyService.saveChange(t, currentUser(), "assignee", oldValue, newValue);

            t.setAssignee(req.getAssignee());
        }

        t.setUpdatedAt(Instant.now());
        return ticketRepo.save(t);
    }

    public void delete(Long projectId, Long ticketId) {
        Ticket t = get(projectId, ticketId);
        ticketRepo.delete(t);
    }
}

