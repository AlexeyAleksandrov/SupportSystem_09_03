package ru.mirea.supportsystem.supportsystem_09_03.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Getter
@AllArgsConstructor
public enum TicketStatus {
    NEW("Создана"),
    IN_PROGRESS("В процессе"),
    RESOLVED("Выполнена"),
    CLOSED("Закрыта");

    private String name;
}
