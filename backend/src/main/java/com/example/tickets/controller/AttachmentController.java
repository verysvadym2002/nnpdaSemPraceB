
package com.example.tickets.controller;
import com.example.tickets.dto.AttachmentResponse;
import com.example.tickets.model.Attachment;
import com.example.tickets.model.Ticket;
import com.example.tickets.repo.AttachmentRepository;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.service.AttachmentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@SecurityRequirement(name = "BearerAuth")
@RestController
@RequestMapping("/tickets/{ticketId}/attachments")
public class AttachmentController {

    private final TicketRepository ticketRepo;
    private final AttachmentRepository attachmentRepo;

    private final Path uploadDir = Paths.get("uploads");

    public AttachmentController(TicketRepository t, AttachmentRepository a) throws IOException {
        this.ticketRepo = t;
        this.attachmentRepo = a;

        Files.createDirectories(uploadDir); // ensure directory exists
    }

    @PostMapping
    public AttachmentResponse upload(@PathVariable Long ticketId,
                                     @RequestParam("file") MultipartFile file)
            throws IOException {

        Ticket ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadDir.resolve(fileName);

        Files.copy(file.getInputStream(), filePath);

        Attachment a = new Attachment();
        a.setFileName(file.getOriginalFilename());
        a.setContentType(file.getContentType());
        a.setSize(file.getSize());
        a.setPath(filePath.toString());
        a.setTicket(ticket);

        return AttachmentResponse.fromEntity(attachmentRepo.save(a));
    }

    @GetMapping
    public List<AttachmentResponse> list(@PathVariable Long ticketId) {
        return attachmentRepo.findAllByTicketId(ticketId)
                .stream()
                .map(AttachmentResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{attachmentId}")
    public ResponseEntity<byte[]> download(@PathVariable Long attachmentId) throws IOException {

        Attachment a = attachmentRepo.findById(attachmentId)
                .orElseThrow(() -> new RuntimeException("Attachment not found"));

        byte[] bytes = Files.readAllBytes(Path.of(a.getPath()));

        return ResponseEntity.ok()
                .header("Content-Type", a.getContentType())
                .header("Content-Disposition", "attachment; filename=\"" + a.getFileName() + "\"")
                .body(bytes);
    }

    @DeleteMapping("/{attachmentId}")
    public void delete(@PathVariable Long attachmentId) throws IOException {

        Attachment a = attachmentRepo.findById(attachmentId)
                .orElseThrow(() -> new RuntimeException("Attachment not found"));

        Files.deleteIfExists(Path.of(a.getPath()));

        attachmentRepo.delete(a);
    }
}
