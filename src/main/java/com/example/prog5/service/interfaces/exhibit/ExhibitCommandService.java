package com.example.prog5.service.interfaces.exhibit;


import com.example.prog5.domain.Exhibit;

import java.util.List;

public interface ExhibitCommandService {

    void deleteExhibit(int id);
    Exhibit createExhibit(Exhibit exhibit, List<Integer> museumIds);
}