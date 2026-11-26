package ru.mirea.supportsystem.supportsystem_09_03.exceptions;

public class TicketNotFoundException extends RuntimeException {
    public TicketNotFoundException() {
        super("Ошибка! Билет не найден!");
    }

    public TicketNotFoundException(Long id) {
        super("Билет с " + id + " не найден!");
    }
}
