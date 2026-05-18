package com.example.prog5.service.interfaces.museum;


import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;

import java.util.List;

public interface MuseumQueryService {

    List<Museum> getAllMuseums();
    List<Museum> getMuseumsByType(MuseumType type);
    Museum getMuseumById(int id);

    List<Exhibit> getExhibitsForMuseum(int museumId);

    List<Museum> searchMuseums(String text);
}