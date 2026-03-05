package com.example.prog5.webapi.dto;

import com.example.prog5.domain.enums.MuseumType;

public record MuseumDto(
        int id,
        String name,
        String location,
        int visitorCapacity,
        double rating,
        MuseumType type,
        boolean isPublic,
        String imageFileName
) {
}