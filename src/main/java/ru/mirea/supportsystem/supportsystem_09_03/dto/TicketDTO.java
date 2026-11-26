package ru.mirea.supportsystem.supportsystem_09_03.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import ru.mirea.supportsystem.supportsystem_09_03.models.Ticket;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TicketDTO {
    Long id;
    String name;
    String description;
    String status;

    public TicketDTO(Ticket ticket) {
        this.id = ticket.getId();
        this.name = ticket.getName();
        this.description = ticket.getDescription();
        this.status = ticket.getStatus().getName();
    }
}
