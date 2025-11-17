package com.example.tickets.controller;

import com.example.tickets.dto.UpdateProfileRequest;
import com.example.tickets.dto.UserProfileResponse;
import com.example.tickets.model.User;
import com.example.tickets.repo.UserRepository;
import com.example.tickets.security.SecurityUser;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/me")
@SecurityRequirement(name = "BearerAuth")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserRepository userRepo;

    @GetMapping
    public UserProfileResponse getMe(@AuthenticationPrincipal SecurityUser currentUser) {
        return UserProfileResponse.fromEntity(currentUser.getUser());
    }

    @PutMapping
    public UserProfileResponse updateMe(@RequestBody UpdateProfileRequest req,
                                        @AuthenticationPrincipal SecurityUser currentUser) {

        User u = currentUser.getUser();

        if (req.getUsername() != null) u.setUsername(req.getUsername());
        if (req.getEmail() != null) u.setEmail(req.getEmail());

        userRepo.save(u);

        return UserProfileResponse.fromEntity(u);
    }
}


