package com.example.tickets.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ResetPasswordRequest {

    @NotBlank(message = "Reset token must not be empty")
    private String token;

    @NotBlank(message = "New password must not be empty")
    private String newPassword;
}
