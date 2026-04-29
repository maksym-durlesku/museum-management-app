package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;

public record MuseumListItemViewModel(
        int id,
        String name,
        String location,
        double rating,
        MuseumType type,
        String imageFileName,
        boolean canModify
) {
    public static MuseumListItemViewModel from(final Museum museum, final boolean canModify) {
        return new MuseumListItemViewModel(
                museum.getMuseumID(),
                museum.getName(),
                museum.getLocation(),
                museum.getRating(),
                museum.getType(),
                museum.getImageFileName(),
                canModify
        );
    }
}