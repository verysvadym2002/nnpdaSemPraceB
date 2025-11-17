package com.example.tickets.controller;

import com.example.tickets.dto.UserProfileResponse;
import com.example.tickets.dto.TicketResponse;
import com.example.tickets.model.User;
import com.example.tickets.repo.UserRepository;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.security.SecurityUser;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@SecurityRequirement(name = "BearerAuth")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepo;
    private final TicketRepository ticketRepo;

    // 🔹 /users/me/tickets — OK
    @GetMapping("/me/tickets")
    public List<TicketResponse> myTickets(@AuthenticationPrincipal SecurityUser currentUser) {
        User u = currentUser.getUser();

        return ticketRepo.findAllByAssignee(u)
                .stream()
                .map(TicketResponse::fromEntity)
                .toList();
    }

    // Sem můžeš doplnit ADMIN endpoints: list, delete user, change roles
}



