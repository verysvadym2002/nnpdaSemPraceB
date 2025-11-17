package com.example.tickets.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserProfileResponse {
    private Long id;
    private String username;
    private String email;

    public static UserProfileResponse fromEntity(com.example.tickets.model.User u) {
        UserProfileResponse r = new UserProfileResponse();
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        return r;
    }
}

