package com.example.prog5.service.interfaces.museum;


import com.example.prog5.domain.Museum;

import java.util.List;

public interface MuseumAnalyticsService {

    List<Museum> getMuseumsWithMoreThan(int minExhibits);
}