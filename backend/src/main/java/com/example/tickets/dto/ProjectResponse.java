package com.example.tickets.dto;

import com.example.tickets.model.Project;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private String ownerUsername;
    private String status;

    public static ProjectResponse fromEntity(Project p){
        ProjectResponse r = new ProjectResponse();
        r.setId(p.getId());
        r.setName(p.getName());
        r.setDescription(p.getDescription());
        r.setOwnerUsername(p.getOwner()!=null ? p.getOwner().getUsername() : null);
        r.setStatus(p.getStatus()!=null? p.getStatus().name(): null);
        return r;
    }
}


