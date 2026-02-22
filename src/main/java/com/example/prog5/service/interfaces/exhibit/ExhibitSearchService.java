package com.example.prog5.service.interfaces.exhibit;


import com.example.prog5.domain.Exhibit;

import java.util.List;

public interface ExhibitSearchService {

    List<Exhibit> findByTitleContainingIgnoreCase(String text);
    List<Exhibit> findByEstimatedValueGreaterThan(double minValue);
}