package com.example.tickets.controller;

import com.example.tickets.dto.ChangePasswordRequest;
import com.example.tickets.dto.LoginRequest;
import com.example.tickets.dto.RegisterRequest;
import com.example.tickets.dto.ResetPasswordRequest;
import com.example.tickets.security.SecurityUser;
import com.example.tickets.service.AuthService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@SecurityRequirement(name = "BearerAuth")
public class AuthController {

    private final AuthService svc;

    public AuthController(AuthService svc){
        this.svc = svc;
    }

    // ----------------------------------------------------------------------
    // REQUEST PASSWORD RESET (vygeneruje token)
    // ----------------------------------------------------------------------
    @PostMapping("/request-password-reset")
    public ResponseEntity<String> requestPasswordReset(@RequestParam String email){
        String token = svc.requestPasswordReset(email);
        return ResponseEntity.ok(token); // pro testování vracíme token
    }

    // ----------------------------------------------------------------------
    // RESET PASSWORD (jen ADMIN)
    // ----------------------------------------------------------------------
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequest req,
            @AuthenticationPrincipal SecurityUser currentUser
    ){
        // jen admin
        if (!currentUser.getUser().getRoles().contains("ADMIN")) {
            throw new RuntimeException("Forbidden");
        }

        svc.resetPassword(req.getToken(), req.getNewPassword());

        return ResponseEntity.ok("Password reset");
    }

    // ----------------------------------------------------------------------
    // CHANGE PASSWORD (uživatel mění vlastní heslo)
    // ----------------------------------------------------------------------
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestBody ChangePasswordRequest req,
            @AuthenticationPrincipal SecurityUser currentUser
    ){
        svc.changePassword(currentUser.getUser(), req.getOldPassword(), req.getNewPassword());
        return ResponseEntity.ok("Password changed");
    }

    // ----------------------------------------------------------------------
    // REGISTER
    // ----------------------------------------------------------------------
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest req){
        svc.register(req.getUsername(), req.getEmail(), req.getPassword());
        return ResponseEntity.ok("registered");
    }

    // ----------------------------------------------------------------------
    // LOGIN
    // ----------------------------------------------------------------------
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(svc.login(req.getUsername(), req.getPassword()));
    }
}





