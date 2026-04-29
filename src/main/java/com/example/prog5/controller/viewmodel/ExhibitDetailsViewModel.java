package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;

import java.time.LocalDate;

public record ExhibitDetailsViewModel(
        int id,
        String title,
        String description,
        LocalDate creationDate,
        int numberOfItems,
        double estimatedValue,
        ExhibitCategory category,
        boolean onDisplay,
        String imageFileName
) {
    public static ExhibitDetailsViewModel from(final Exhibit exhibit) {
        return new ExhibitDetailsViewModel(
                exhibit.getExhibitID(),
                exhibit.getTitle(),
                exhibit.getDescription(),
                exhibit.getCreationDate(),
                exhibit.getNumberOfItems(),
                exhibit.getEstimatedValue(),
                exhibit.getCategory(),
                exhibit.isOnDisplay(),
                exhibit.getImageFileName()
        );
    }
}