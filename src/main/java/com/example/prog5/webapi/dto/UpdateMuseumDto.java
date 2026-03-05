package com.example.prog5.webapi.dto;

import com.example.prog5.domain.enums.MuseumType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record UpdateMuseumDto(
        @Size(min = 2, max = 200) String name,
        @Size(min = 5, max = 300) String location,
        @Min(1) Integer visitorCapacity,
        @DecimalMin("0.0") @DecimalMax("5.0") Double rating,
        MuseumType type,
        Boolean isPublic,
        @Size(max = 255) String imageFileName
) {
}