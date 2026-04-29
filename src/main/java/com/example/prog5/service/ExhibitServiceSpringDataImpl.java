package com.example.prog5.service;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import com.example.prog5.service.interfaces.exhibit.ExhibitCommandService;
import com.example.prog5.service.interfaces.exhibit.ExhibitQueryService;
import com.example.prog5.service.interfaces.exhibit.ExhibitSearchService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ExhibitServiceSpringDataImpl
        implements ExhibitQueryService, ExhibitCommandService, ExhibitSearchService {

    private final ExhibitJpaRepository exhibitJpaRepository;
    private final ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;
    private final MuseumJpaRepository museumJpaRepository;

    public ExhibitServiceSpringDataImpl(ExhibitJpaRepository exhibitJpaRepository, ExhibitMuseumJpaRepository exhibitMuseumJpaRepository, MuseumJpaRepository museumJpaRepository) {
        this.exhibitJpaRepository = exhibitJpaRepository;
        this.exhibitMuseumJpaRepository = exhibitMuseumJpaRepository;
        this.museumJpaRepository = museumJpaRepository;
    }

    @Override
    public List<Exhibit> getAllExhibits() {
        return exhibitJpaRepository.findAll();
    }

    @Override
    public List<Exhibit> getExhibitsByCategory(ExhibitCategory category) {
        return exhibitJpaRepository.findByCategory(category);
    }

    @Override
    public Exhibit getExhibitById(int id) {
        return exhibitJpaRepository.findByIdWithMuseums(id)
                .orElseThrow(() -> NotFoundException.forExhibit(id));
    }

    @Override
    public List<Museum> getMuseumsForExhibit(int exhibitId) {
        Exhibit exhibit = exhibitJpaRepository.findByIdWithMuseums(exhibitId)
                .orElseThrow(() -> NotFoundException.forExhibit(exhibitId));

        return exhibit.getExhibitMuseums()
                .stream()
                .map(ExhibitMuseum::getMuseum)
                .distinct()
                .toList();
    }

    @Override
    public void deleteExhibit(int id) {
        Exhibit exhibit = exhibitJpaRepository.findById(id)
                .orElseThrow(() -> NotFoundException.forExhibit(id));

        exhibitMuseumJpaRepository.deleteByExhibit_ExhibitID(id);

        exhibitJpaRepository.delete(exhibit);
    }

    @Override
    public List<Exhibit> findByTitleContainingIgnoreCase(String text) {
        return exhibitJpaRepository.findByTitleContainingIgnoreCase(text);
    }

    @Override
    public List<Exhibit> findByEstimatedValueGreaterThan(double minValue) {
        return exhibitJpaRepository.findByEstimatedValueGreaterThan(minValue);
    }

    @Override
    public Exhibit createExhibit(Exhibit exhibit, List<Integer> museumIds) {
        Exhibit saved = exhibitJpaRepository.save(exhibit);

        if (museumIds == null || museumIds.isEmpty()) {
            return saved;
        }

        List<ExhibitMuseum> links = museumIds.stream()
                .filter(id -> id != null)
                .distinct()
                .map(museumId -> {
                    Museum m = museumJpaRepository.findById(museumId)
                            .orElseThrow(() -> NotFoundException.forMuseum(museumId));
                    ExhibitMuseum link = new ExhibitMuseum();
                    link.setExhibit(saved);
                    link.setMuseum(m);
                    return link;
                })
                .toList();

        exhibitMuseumJpaRepository.saveAll(links);
        return saved;
    }
}
