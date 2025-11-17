package com.example.tickets.repo;

import com.example.tickets.model.Attachment;
import com.example.tickets.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {

    List<Attachment> findAllByTicketId(Long ticketId);
    List<Attachment> findByTicket(Ticket ticket);
}

