package com.example.tickets.dto;

import com.example.tickets.model.Ticket;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter @Setter
public class TicketResponse {

    private Long id;
    private String title;
    private String description;
    private String type;        // enum -> String
    private String priority;    // enum -> String
    private String state;       // enum -> String

    private Instant updatedAt;

    private Long projectId;
    private String projectName;

    private Long assigneeId;
    private String assigneeUsername;

    public static TicketResponse fromEntity(Ticket t) {
        TicketResponse r = new TicketResponse();

        r.setId(t.getId());
        r.setTitle(t.getTitle());
        r.setDescription(t.getDescription());

        r.setType(t.getType() != null ? t.getType().name() : null);
        r.setPriority(t.getPriority() != null ? t.getPriority().name() : null);
        r.setState(t.getState() != null ? t.getState().name() : null);

        r.setUpdatedAt(t.getUpdatedAt());

        if (t.getProject() != null) {
            r.setProjectId(t.getProject().getId());
            r.setProjectName(t.getProject().getName());
        }

        if (t.getAssignee() != null) {
            r.setAssigneeId(t.getAssignee().getId());
            r.setAssigneeUsername(t.getAssignee().getUsername());
        }

        return r;
    }
}


