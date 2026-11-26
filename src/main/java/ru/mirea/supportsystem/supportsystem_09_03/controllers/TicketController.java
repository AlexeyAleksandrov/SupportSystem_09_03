package ru.mirea.supportsystem.supportsystem_09_03.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketCreateDTO;
import ru.mirea.supportsystem.supportsystem_09_03.dto.TicketDTO;
import ru.mirea.supportsystem.supportsystem_09_03.exceptions.TicketNotFoundException;
import ru.mirea.supportsystem.supportsystem_09_03.models.Ticket;
import ru.mirea.supportsystem.supportsystem_09_03.models.User;
import ru.mirea.supportsystem.supportsystem_09_03.services.TicketService;
import ru.mirea.supportsystem.supportsystem_09_03.services.TicketServiceIml;
import ru.mirea.supportsystem.supportsystem_09_03.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@AllArgsConstructor
public class TicketController {

    private TicketService ticketService;
    private UserService userService;

    @GetMapping
    private List<TicketDTO> getTickets() {
        return ticketService.getTickets();
    }

    @GetMapping("/limit")
    private List<String> getTicketsByLimit(@RequestParam(name = "limit", required = true) int limit,
                                           @RequestParam(name = "offset", required = true, defaultValue = "50") int offset) {
        return List.of("Билет 1", "Билет 2", "Билет 3", String.valueOf(limit), String.valueOf(offset));
    }

    @GetMapping("/{id}")
    private TicketDTO getTicketById(@PathVariable(name = "id") Long id) {
        return ticketService.getTicketById(id);
    }

    @PostMapping("/{user_id}")
    private TicketDTO createTicket(@RequestBody TicketCreateDTO ticketCreateDTO,
                                   @PathVariable(name = "user_id") Long userId) {
        User user = userService.getUserById(userId);
        return ticketService.createTicket(ticketCreateDTO, user);
    }

}
