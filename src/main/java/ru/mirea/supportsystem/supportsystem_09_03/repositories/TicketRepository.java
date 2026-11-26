package ru.mirea.supportsystem.supportsystem_09_03.repositories;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mirea.supportsystem.supportsystem_09_03.models.Ticket;
import ru.mirea.supportsystem.supportsystem_09_03.models.TicketStatus;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    public List<Ticket> findAllByStatus(TicketStatus status);
    public List<Ticket> findAllByCreatedBy(User user);
}