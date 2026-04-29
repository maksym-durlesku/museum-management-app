package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;

import java.time.LocalDate;

public record MuseumDetailsViewModel(
        int id,
        String name,
        String location,
        LocalDate establishedDate,
        int visitorCapacity,
        double rating,
        MuseumType type,
        boolean isPublic,
        String imageFileName,
        boolean canModify
) {
    public static MuseumDetailsViewModel from(final Museum museum, final boolean canModify) {
        return new MuseumDetailsViewModel(
                museum.getMuseumID(),
                museum.getName(),
                museum.getLocation(),
                museum.getEstablishedDate(),
                museum.getVisitorCapacity(),
                museum.getRating(),
                museum.getType(),
                museum.isPublic(),
                museum.getImageFileName(),
                canModify
        );
    }
}