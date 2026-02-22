package com.example.prog5.service;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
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

    public ExhibitServiceSpringDataImpl(ExhibitJpaRepository exhibitJpaRepository, ExhibitMuseumJpaRepository exhibitMuseumJpaRepository) {
        this.exhibitJpaRepository = exhibitJpaRepository;
        this.exhibitMuseumJpaRepository = exhibitMuseumJpaRepository;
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
        return exhibitJpaRepository.findByIdWithMuseums(id).orElse(null);
    }

    @Override
    public List<Museum> getMuseumsForExhibit(int exhibitId) {
        Exhibit exhibit = exhibitJpaRepository.findByIdWithMuseums(exhibitId).orElse(null);
        if (exhibit == null) return List.of();

        return exhibit.getExhibitMuseums()
                .stream()
                .map(ExhibitMuseum::getMuseum)
                .distinct()
                .toList();
    }

    @Override
    public void deleteExhibit(int id) {
        Exhibit exhibit = exhibitJpaRepository.findById(id).orElse(null);
        if (exhibit == null) return;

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
}
