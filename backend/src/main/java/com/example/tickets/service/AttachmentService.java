package com.example.tickets.service;

import com.example.tickets.model.Attachment;
import com.example.tickets.model.Ticket;
import com.example.tickets.repo.AttachmentRepository;
import com.example.tickets.repo.ProjectRepository;
import com.example.tickets.repo.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttachmentService {

    private final AttachmentRepository repo;
    private final TicketRepository ticketRepo;

    public AttachmentService(AttachmentRepository repo, TicketRepository ticketRepo, ProjectRepository projectRepo) {
        this.repo = repo;
        this.ticketRepo = ticketRepo;
    }

    public List<Attachment> listForTicket(Long ticketId) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();
        return repo.findByTicket(t);
    }

    public Attachment addToTicket(Long ticketId, String path) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();

        Attachment a = new Attachment();
        a.setTicket(t);
        a.setPath(path); // sem ukládáme cestu/URL

        return repo.save(a);
    }
}

