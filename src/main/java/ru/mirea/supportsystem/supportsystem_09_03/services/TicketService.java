package ru.mirea.supportsystem.supportsystem_09_03.services;

import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketCreateDTO;
import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketDTO;
import ru.mirea.supportsystem.supportsystem_09_03.models.Ticket;
import ru.mirea.supportsystem.supportsystem_09_03.models.User;

import java.util.List;

public interface TicketService {
    List<TicketDTO> getTickets();
    TicketDTO getTicketById(Long id);
    TicketDTO createTicket(TicketCreateDTO ticketCreateDTO, User user);
    TicketDTO updateTicket(TicketDTO ticketDTO);
    void deleteTicket(Long id);
}
