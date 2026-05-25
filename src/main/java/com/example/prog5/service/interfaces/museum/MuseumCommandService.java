package com.example.prog5.service.interfaces.museum;


import com.example.prog5.domain.Museum;

import java.io.InputStream;
import java.util.List;

public interface MuseumCommandService {

    void deleteMuseum(int id);
    Museum createMuseum(int userId, Museum museum, List<Integer> exhibitIds);
    Museum update(int id, Museum museum);
    boolean canModify(int userId, int museumId);

    void importMuseum(InputStream inputStream);
}