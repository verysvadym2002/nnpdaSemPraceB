package com.example.tickets.dto;

import com.example.tickets.model.TicketHistory;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter @Setter
public class TicketHistoryResponse {

    private Long id;
    private String fieldName;
    private String oldValue;
    private String newValue;
    private Instant changedAt;
    private String changedBy;

    public static TicketHistoryResponse fromEntity(TicketHistory h) {
        TicketHistoryResponse r = new TicketHistoryResponse();
        r.setId(h.getId());
        r.setFieldName(h.getFieldName());
        r.setOldValue(h.getOldValue());
        r.setNewValue(h.getNewValue());
        r.setChangedAt(h.getChangedAt());
        r.setChangedBy(h.getChangedBy() != null ? h.getChangedBy().getUsername() : null);
        return r;
    }
}


