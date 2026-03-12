package com.example.prog5.service;


import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.ExhibitJpaRepository;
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
    private final ExhibitJpaRepository exhibitJpaRepository;

    public MuseumServiceSpringDataImpl(MuseumJpaRepository museumJpaRepository,
                                       ExhibitMuseumJpaRepository exhibitMuseumJpaRepository,
                                       ExhibitJpaRepository exhibitJpaRepository) {
        this.museumJpaRepository = museumJpaRepository;
        this.exhibitMuseumJpaRepository = exhibitMuseumJpaRepository;
        this.exhibitJpaRepository = exhibitJpaRepository;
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

    @Override
    public Museum createMuseum(Museum museum, List<Integer> exhibitIds) {
        Museum saved = museumJpaRepository.save(museum);

        if (exhibitIds == null || exhibitIds.isEmpty()) {
            return saved;
        }


        List<ExhibitMuseum> links = exhibitIds.stream()
                .filter(id -> id != null)
                .distinct()
                .map(exhibitId -> {
                    Exhibit e = exhibitJpaRepository.findById(exhibitId)
                            .orElseThrow(() -> NotFoundException.forExhibit(exhibitId));
                    ExhibitMuseum link = new ExhibitMuseum();
                    link.setMuseum(saved);
                    link.setExhibit(e);
                    return link;
                })
                .toList();

        exhibitMuseumJpaRepository.saveAll(links);
        return saved;
    }

    @Override
    public Museum add(Museum museum) {
        return museumJpaRepository.save(museum);
    }

    @Override
    public Museum update(int id, Museum updatedMuseum) {

        Museum museum = museumJpaRepository.findById(id)
                .orElseThrow(() -> NotFoundException.forMuseum(id));

        museum.setName(updatedMuseum.getName());
        museum.setLocation(updatedMuseum.getLocation());
        museum.setVisitorCapacity(updatedMuseum.getVisitorCapacity());
        museum.setRating(updatedMuseum.getRating());
        museum.setType(updatedMuseum.getType());
        museum.setPublic(updatedMuseum.isPublic());
        museum.setImageFileName(updatedMuseum.getImageFileName());

        return museumJpaRepository.save(museum);
    }
}
