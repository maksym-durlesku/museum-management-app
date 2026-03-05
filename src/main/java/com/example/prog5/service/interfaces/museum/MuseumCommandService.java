package com.example.prog5.service.interfaces.museum;


import com.example.prog5.domain.Museum;

import java.util.List;

public interface MuseumCommandService {

    void deleteMuseum(int id);
    Museum createMuseum(Museum museum, List<Integer> exhibitIds);
    Museum add(Museum museum);
    Museum update(int id, Museum museum);
}