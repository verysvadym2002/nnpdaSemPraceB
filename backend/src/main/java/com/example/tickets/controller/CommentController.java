package com.example.tickets.controller;

import com.example.tickets.dto.CreateCommentRequest;
import com.example.tickets.dto.CommentResponse;
import com.example.tickets.security.SecurityUser;
import com.example.tickets.service.CommentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets/{ticketId}/comments")
@SecurityRequirement(name = "BearerAuth")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService c) {
        this.service = c;
    }

    @GetMapping
    public List<CommentResponse> list(@PathVariable Long ticketId) {
        return service.list(ticketId)
                .stream()
                .map(CommentResponse::fromEntity)
                .toList();
    }

    @PostMapping
    public CommentResponse add(
            @PathVariable Long ticketId,
            @RequestBody CreateCommentRequest req,
            @AuthenticationPrincipal SecurityUser currentUser
    ) {
        return CommentResponse.fromEntity(
                service.add(ticketId, req.getText(), currentUser.getUser())
        );
    }
}

