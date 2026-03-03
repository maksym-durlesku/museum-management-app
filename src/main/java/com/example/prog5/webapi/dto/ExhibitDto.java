package com.example.prog5.webapi.dto;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;

public record ExhibitDto(int id, String title, ExhibitCategory category) {

    public static ExhibitDto fromExhibit (final Exhibit exhibit) {
        return new ExhibitDto(
                exhibit.getExhibitID(),
                exhibit.getTitle(),
                exhibit.getCategory()
        );
    }

}
