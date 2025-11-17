
package com.example.tickets.repo;
import com.example.tickets.model.Ticket;
import com.example.tickets.model.Project;
import com.example.tickets.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findAllByProject(Project project);
    Optional<Ticket> findByIdAndProject(Long id, Project project);
    List<Ticket> findAllByProjectId(Long projectId);
    List<Ticket> findAllByAssignee(User assignee);
}
