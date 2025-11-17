package com.example.tickets.controller;

import com.example.tickets.enums.TicketPriority;
import com.example.tickets.enums.TicketState;
import com.example.tickets.enums.TicketType;
import com.example.tickets.model.*;
import com.example.tickets.repo.ProjectRepository;
import com.example.tickets.repo.TicketRepository;
import com.example.tickets.repo.UserRepository;
import com.example.tickets.security.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class UserAdminController {

    private final UserRepository userRepo;
    private final ProjectRepository projectRepo;
    private final TicketRepository ticketRepo;

    // ⭐ Kontrola ADMIN role
    private void assertAdmin(SecurityUser currentUser) {
        if (!currentUser.getUser().getRoles().contains("ROLE_ADMIN")) {
            throw new RuntimeException("Forbidden — ADMIN only");
        }
    }

    // ➤ ADMIN – Seznam všech uživatelů
    @GetMapping
    public List<User> getAllUsers(@AuthenticationPrincipal SecurityUser currentUser) {
        assertAdmin(currentUser);
        return userRepo.findAll();
    }

    // ➤ ADMIN – Detail uživatele
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id,
                        @AuthenticationPrincipal SecurityUser currentUser) {
        assertAdmin(currentUser);
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ➤ ADMIN – Mazání uživatele
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id,
                           @AuthenticationPrincipal SecurityUser currentUser) {
        assertAdmin(currentUser);
        userRepo.deleteById(id);
    }

    // ➤ ADMIN – Změna role uživatele
    @PutMapping("/{id}/role")
    public User changeRole(@PathVariable Long id,
                           @RequestParam String role,
                           @AuthenticationPrincipal SecurityUser currentUser) {

        assertAdmin(currentUser);

        User u = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role.toUpperCase();
        }

        u.getRoles().clear();
        u.getRoles().add(role);

        return userRepo.save(u);
    }

    // ---------------------------------------------------------------
    // ⭐ ADMIN – GENERÁTOR TIKETŮ
    // /admin/users/generate-tickets?count=100
    // ---------------------------------------------------------------
    @PostMapping("/generate-tickets")
    public Map<String, Object> generateTickets(
            @RequestParam(defaultValue = "100") int count,
            @AuthenticationPrincipal SecurityUser currentUser
    ) {
        assertAdmin(currentUser);

        List<Project> projects = projectRepo.findAll();
        List<User> users = userRepo.findAll();

        if (projects.isEmpty()) throw new RuntimeException("No projects found.");
        if (users.isEmpty()) throw new RuntimeException("No users found.");

        Random rand = new Random();

        int created = 0;

        for (int i = 0; i < count; i++) {

            Project project = projects.get(rand.nextInt(projects.size()));

            Ticket t = new Ticket();
            t.setProject(project);
            t.setUpdatedAt(Instant.now().minusSeconds(rand.nextInt(60 * 60 * 24 * 180))); // až 6 měsíců zpět
            t.setTitle("AutoTicket #" + UUID.randomUUID().toString().substring(0, 6));
            t.setDescription("Generated ticket for testing.");
            t.setType(TicketType.values()[rand.nextInt(TicketType.values().length)]);
            t.setPriority(TicketPriority.values()[rand.nextInt(TicketPriority.values().length)]);
            t.setState(TicketState.values()[rand.nextInt(TicketState.values().length)]);
            t.setAssignee(users.get(rand.nextInt(users.size())));

            ticketRepo.save(t);
            created++;
        }

        return Map.of(
                "status", "ok",
                "requested", count,
                "created", created
        );
    }
}

