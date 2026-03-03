package com.example.prog5.controller;

import com.example.prog5.domain.exception.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(NotFoundException.class)
    public Object notFound(final Model model,
                           final NotFoundException e,
                           final HttpServletRequest req) {
        if (req.getRequestURI().startsWith("/api")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDto(e.getMessage()));
        }
        model.addAttribute("message", e.getMessage());
        return "not-found";
    }

    private record ErrorDto(String message) {
    }
}
