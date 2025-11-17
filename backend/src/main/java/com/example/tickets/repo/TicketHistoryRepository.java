package com.example.tickets.repo;

import com.example.tickets.model.TicketHistory;
import com.example.tickets.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketHistoryRepository extends JpaRepository<TicketHistory, Long> {

    List<TicketHistory> findByTicketOrderByChangedAtDesc(Ticket ticket);

    List<TicketHistory> findAllByTicketId(Long ticketId);
}

