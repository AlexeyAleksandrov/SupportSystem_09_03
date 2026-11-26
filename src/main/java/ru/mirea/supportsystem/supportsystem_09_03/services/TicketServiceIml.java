package ru.mirea.supportsystem.supportsystem_09_03.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketCreateDTO;
import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketDTO;
import ru.mirea.supportsystem.supportsystem_09_03.exceptions.TicketNotFoundException;
import ru.mirea.supportsystem.supportsystem_09_03.models.Ticket;
import ru.mirea.supportsystem.supportsystem_09_03.models.TicketStatus;
import ru.mirea.supportsystem.supportsystem_09_03.models.User;
import ru.mirea.supportsystem.supportsystem_09_03.repositories.TicketRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class TicketServiceIml implements  TicketService {

    private TicketRepository ticketRepository;

    @Override
    public List<TicketDTO> getTickets() {
        return ticketRepository.findAll().stream()
                .map(ticket -> new TicketDTO(ticket))
                .toList();
    }

    @Override
    public TicketDTO getTicketById(Long id) {
        return ticketRepository.findById(id)
                .map(ticket -> new TicketDTO(ticket))
                .orElseThrow(() -> new TicketNotFoundException(id));
    }

    @Override
    public TicketDTO createTicket(TicketCreateDTO ticketCreateDTO, User user) {
        Ticket ticket = new Ticket();

        ticket.setName(ticketCreateDTO.getName());
        ticket.setDescription(ticketCreateDTO.getDescription());
        ticket.setStatus(TicketStatus.NEW);

        ticket.setCreatedBy(user);

        ticket = ticketRepository.save(ticket);

        return new TicketDTO(ticket);
    }

    @Override
    public TicketDTO updateTicket(TicketDTO ticketDTO) {
        return null;
    }

    @Override
    public void deleteTicket(Long id) {

    }
}
