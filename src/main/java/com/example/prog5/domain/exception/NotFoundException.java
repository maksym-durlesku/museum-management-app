package com.example.prog5.domain.exception;

public class NotFoundException extends RuntimeException {

    private NotFoundException(final String message) {
        super(message);
    }

    public static NotFoundException forMuseum(final int museumId) {
        return new NotFoundException("Museum #" + museumId + " not found");
    }

    public static NotFoundException forExhibit(final int exhibitId) {
        return new NotFoundException("Exhibit #" + exhibitId + " not found");
    }
}
