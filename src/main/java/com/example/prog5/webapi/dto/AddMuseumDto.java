package com.example.prog5.webapi.dto;


import com.example.prog5.domain.enums.MuseumType;
import jakarta.validation.constraints.*;

public record AddMuseumDto(
        @NotBlank @Size(min = 2, max = 200) String name,
        @NotBlank @Size(min = 5, max = 300) String location,
        @NotNull @Min(1) Integer visitorCapacity,
        @NotNull @DecimalMin("0.0") @DecimalMax("5.0") Double rating,
        @NotNull MuseumType type,
        @NotNull Boolean isPublic,
        @Size(max = 255) String imageFileName
) {
}
