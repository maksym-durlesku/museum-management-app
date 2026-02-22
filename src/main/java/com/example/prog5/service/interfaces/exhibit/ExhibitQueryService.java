package com.example.prog5.service.interfaces.exhibit;


import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.ExhibitCategory;

import java.util.List;

public interface ExhibitQueryService {

    List<Exhibit> getAllExhibits();
    List<Exhibit> getExhibitsByCategory(ExhibitCategory category);
    Exhibit getExhibitById(int id);

    List<Museum> getMuseumsForExhibit(int exhibitId);
}