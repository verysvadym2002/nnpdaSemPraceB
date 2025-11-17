package com.example.tickets.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Getter @Setter
@Table(name = "attachments")
public class Attachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String contentType;
    private long size;

    private String path; // fyzická cesta k uloženému souboru

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
}
