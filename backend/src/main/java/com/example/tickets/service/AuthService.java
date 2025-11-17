package com.example.tickets.service;

import com.example.tickets.model.User;
import com.example.tickets.repo.UserRepository;
import com.example.tickets.security.SecurityUser;
import java.util.UUID;
import java.time.temporal.ChronoUnit;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // Pseudokód pro metody v AuthService
    public String requestPasswordReset(String email){
        User u = userRepo.findByEmail(email).orElseThrow();
        String token = UUID.randomUUID().toString();
        u.setResetToken(token);
        u.setResetTokenExpiry(Instant.now().plus(10, ChronoUnit.MINUTES));
        userRepo.save(u);
        // v reálném světě pošli e-mail s odkazem /reset-password?token=...
        return token;
    }

    public void resetPassword(String token, String newPassword){
        User u = userRepo.findAll().stream()
                .filter(x -> token.equals(x.getResetToken()))
                .findFirst().orElseThrow();
        if(u.getResetTokenExpiry()==null || u.getResetTokenExpiry().isBefore(Instant.now()))
            throw new RuntimeException("Token expired");
        u.setPassword(passwordEncoder.encode(newPassword));
        u.setResetToken(null);
        u.setResetTokenExpiry(null);
        userRepo.save(u);
    }

    public void changePassword(User current, String oldPassword, String newPassword){
        if(!passwordEncoder.matches(oldPassword, current.getPassword())) throw new RuntimeException("Bad creds");
        current.setPassword(passwordEncoder.encode(newPassword));
        userRepo.save(current);
    }


    public AuthService(UserRepository userRepo, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public User register(String username, String email, String password) {
        if (userRepo.existsByUsername(username)) throw new RuntimeException("Username exists");
        if (userRepo.existsByEmail(email)) throw new RuntimeException("Email exists");

        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(password));
        u.getRoles().add("ROLE_USER");

        return userRepo.save(u);
    }

    public String login(String username, String password){
        User u = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, u.getPassword()))
            throw new RuntimeException("Bad creds");

        // ✔ Zabalíme User do UserDetails
        SecurityUser userDetails = new SecurityUser(u);

        // ✔ Nyní je vstup validní
        return jwtService.generateToken(userDetails);
    }
}

