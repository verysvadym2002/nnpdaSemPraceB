package com.example.tickets.dto;

import com.example.tickets.enums.TicketPriority;
import com.example.tickets.enums.TicketType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CreateTicketRequest {
    @NotBlank
    @Size(min=1, max=160)
    private String title;

    private String description;

    private TicketType type;
    private TicketPriority priority;

    private Long projectId;
    private Long assigneeId;
}



