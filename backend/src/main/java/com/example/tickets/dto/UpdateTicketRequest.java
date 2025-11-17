package com.example.tickets.dto;

import com.example.tickets.enums.TicketPriority;
import com.example.tickets.enums.TicketState;
import com.example.tickets.enums.TicketType;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UpdateTicketRequest {
    private String title;
    private String description;
    private TicketType type;
    private TicketPriority priority;
    private TicketState state;
    private Long assigneeId;
}

