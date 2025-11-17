
package com.example.tickets.service;
import com.example.tickets.model.TicketHistory;
import com.example.tickets.model.Ticket;
import com.example.tickets.model.User;
import com.example.tickets.repo.TicketHistoryRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class TicketHistoryService {

    private final TicketHistoryRepository repo;

    public TicketHistoryService(TicketHistoryRepository repo) {
        this.repo = repo;
    }

    public void saveChange(Ticket ticket, User user, String field, Object oldValue, Object newValue) {
        TicketHistory h = new TicketHistory();
        h.setTicket(ticket);
        h.setChangedBy(user);
        h.setFieldName(field);
        h.setOldValue(oldValue != null ? oldValue.toString() : null);
        h.setNewValue(newValue != null ? newValue.toString() : null);
        h.setChangedAt(Instant.now());
        repo.save(h);
    }

    public List<String> getHistoryStrings(Ticket ticket) {
        return repo.findByTicketOrderByChangedAtDesc(ticket)
                .stream()
                .map(h -> h.getFieldName() + ": " + h.getOldValue() + " -> " + h.getNewValue())
                .collect(Collectors.toList());
    }
}

