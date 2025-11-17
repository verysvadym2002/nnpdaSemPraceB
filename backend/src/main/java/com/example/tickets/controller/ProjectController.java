package com.example.tickets.controller;

import com.example.tickets.dto.CreateProjectRequest;
import com.example.tickets.dto.ProjectResponse;
import com.example.tickets.dto.UpdateProjectRequest;
import com.example.tickets.model.Project;
import com.example.tickets.model.User;
import com.example.tickets.security.SecurityUser;
import com.example.tickets.service.ProjectService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@SecurityRequirement(name = "BearerAuth")
public class ProjectController {

    private final ProjectService projectService;
    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    @PostMapping
    public ProjectResponse create(@Valid @RequestBody CreateProjectRequest req,
                                  @AuthenticationPrincipal SecurityUser current){
        User owner = current.getUser();
        Project p = new Project();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setOwner(owner);
        Project saved = projectService.create(p);
        return ProjectResponse.fromEntity(saved);
    }

    @GetMapping
    public List<ProjectResponse> list(@AuthenticationPrincipal SecurityUser current){
        return projectService.listByOwner(current.getUser()).stream().map(ProjectResponse::fromEntity).toList();
    }

    @GetMapping("/{id}")
    public ProjectResponse get(@PathVariable Long id, @AuthenticationPrincipal SecurityUser current){
        Project p = projectService.getByIdAndOwner(id, current.getUser());
        return ProjectResponse.fromEntity(p);
    }

    @PutMapping("/{id}")
    public ProjectResponse update(@PathVariable Long id, @Valid @RequestBody UpdateProjectRequest req,
                                  @AuthenticationPrincipal SecurityUser current){
        Project existing = projectService.getByIdAndOwner(id, current.getUser());
        Project upd = new Project();
        upd.setName(req.getName());
        upd.setDescription(req.getDescription());
        upd.setStatus(req.getStatus());
        Project saved = projectService.update(existing, upd);
        return ProjectResponse.fromEntity(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @AuthenticationPrincipal SecurityUser current){
        Project p = projectService.getByIdAndOwner(id, current.getUser());
        projectService.delete(p);
    }
}



