package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;

public record ExhibitListItemViewModel(
        int id,
        String title,
        ExhibitCategory category,
        String imageFileName
) {
    public static ExhibitListItemViewModel from(final Exhibit exhibit) {
        return new ExhibitListItemViewModel(
                exhibit.getExhibitID(),
                exhibit.getTitle(),
                exhibit.getCategory(),
                exhibit.getImageFileName()
        );
    }
}