package ru.mirea.supportsystem.supportsystem_09_03.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.mirea.supportsystem.supportsystem_09_03.exceptions.TicketNotFoundException;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(TicketNotFoundException.class)
    private ProblemDetail handleTicketNotFoundException(TicketNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler
    private String handleException(Exception e) {
        return "Произошла ошибка: " + e.getMessage();
    }
}
