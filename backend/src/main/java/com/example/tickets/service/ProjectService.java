package com.example.tickets.service;

import com.example.tickets.enums.ProjectStatus;
import com.example.tickets.model.Project;
import com.example.tickets.model.User;
import com.example.tickets.repo.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProjectService {
    private final ProjectRepository repo;
    public ProjectService(ProjectRepository repo){ this.repo = repo; }

    public Project create(Project p){ p.setStatus(ProjectStatus.ACTIVE); return repo.save(p); }
    public List<Project> listByOwner(User owner){ return repo.findAllByOwner(owner); }
    public Project getByIdAndOwner(Long id, User owner){ return repo.findByIdAndOwner(id, owner).orElseThrow(); }
    public Project update(Project existing, Project update){
        if (update.getName() != null) existing.setName(update.getName());
        if (update.getDescription()!=null) existing.setDescription(update.getDescription());
        if (update.getStatus()!=null) existing.setStatus(update.getStatus());
        return repo.save(existing);
    }
    public void delete(Project p){ repo.delete(p); }
}

