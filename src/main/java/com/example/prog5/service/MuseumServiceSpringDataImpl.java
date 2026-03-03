package com.example.prog5.service;


import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import com.example.prog5.service.interfaces.museum.MuseumAnalyticsService;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MuseumServiceSpringDataImpl
        implements MuseumQueryService, MuseumCommandService, MuseumAnalyticsService {

    private final MuseumJpaRepository museumJpaRepository;
    private final ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;

    public MuseumServiceSpringDataImpl(MuseumJpaRepository museumJpaRepository,
                                       ExhibitMuseumJpaRepository exhibitMuseumJpaRepository) {
        this.museumJpaRepository = museumJpaRepository;
        this.exhibitMuseumJpaRepository = exhibitMuseumJpaRepository;
    }

    @Override
    public List<Museum> getAllMuseums() {
        return museumJpaRepository.findAll();
    }

    @Override
    public List<Museum> getMuseumsByType(MuseumType type) {
        return museumJpaRepository.findByType(type);
    }

    @Override
    public Museum getMuseumById(int id) {
        return museumJpaRepository.findByIdWithCurators(id).orElse(null);
    }

    @Override
    public List<Exhibit> getExhibitsForMuseum(int museumId) {
        museumJpaRepository.findById(museumId).orElseThrow(()-> NotFoundException.forMuseum(museumId));

        return exhibitMuseumJpaRepository.findByMuseumIdWithExhibit(museumId)
                .stream()
                .map(ExhibitMuseum::getExhibit)
                .distinct()
                .toList();
    }

    @Override
    public void deleteMuseum(int id) {
        Museum museum = museumJpaRepository.findById(id).orElseThrow(() -> NotFoundException.forMuseum(id));

        museum.getCurators().forEach(c -> c.setMuseum(null));

        exhibitMuseumJpaRepository.deleteByMuseum_MuseumID(id);

        museumJpaRepository.delete(museum);
    }

    @Override
    public List<Museum> getMuseumsWithMoreThan(int minExhibits) {
        return museumJpaRepository.findMuseumsWithMoreThan(minExhibits);
    }
}
