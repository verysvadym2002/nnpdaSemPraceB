package com.example.tickets.service;

import com.example.tickets.model.Comment;
import com.example.tickets.model.Ticket;
import com.example.tickets.model.User;
import com.example.tickets.repo.CommentRepository;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepo;
    private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    public CommentService(CommentRepository c, TicketRepository t, UserRepository u) {
        this.commentRepo = c;
        this.ticketRepo = t;
        this.userRepo = u;
    }

    public List<Comment> list(Long ticketId) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();
        return commentRepo.findByTicketOrderByCreatedAtAsc(t);
    }

    public Comment add(Long ticketId, String text, User author) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();

        Comment c = new Comment();
        c.setText(text);
        c.setAuthor(author);
        c.setTicket(t);
        c.setCreatedAt(Instant.now());

        return commentRepo.save(c);
    }
}

