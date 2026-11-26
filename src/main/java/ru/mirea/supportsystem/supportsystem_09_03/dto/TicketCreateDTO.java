package ru.mirea.supportsystem.supportsystem_09_03.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketCreateDTO {
    String name;
    String description;
}
