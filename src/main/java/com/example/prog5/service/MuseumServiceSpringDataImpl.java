package com.example.prog5.service;


import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.Role;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import com.example.prog5.service.interfaces.museum.MuseumAnalyticsService;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@Transactional
public class MuseumServiceSpringDataImpl
        implements MuseumQueryService, MuseumCommandService, MuseumAnalyticsService {

    private final MuseumJpaRepository museumJpaRepository;
    private final ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;
    private final ExhibitJpaRepository exhibitJpaRepository;
    private final ApplicationUserJpaRepository applicationUserJpaRepository;
    private static final Logger LOGGER = LoggerFactory.getLogger(MuseumServiceSpringDataImpl.class);

    public MuseumServiceSpringDataImpl(MuseumJpaRepository museumJpaRepository,
                                       ExhibitMuseumJpaRepository exhibitMuseumJpaRepository,
                                       ExhibitJpaRepository exhibitJpaRepository,
                                       ApplicationUserJpaRepository applicationUserJpaRepository) {
        this.museumJpaRepository = museumJpaRepository;
        this.exhibitMuseumJpaRepository = exhibitMuseumJpaRepository;
        this.exhibitJpaRepository = exhibitJpaRepository;
        this.applicationUserJpaRepository = applicationUserJpaRepository;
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
        return museumJpaRepository.findByIdWithCurators(id)
                .orElseThrow(() -> NotFoundException.forMuseum(id));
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
    @PreAuthorize("@museumServiceSpringDataImpl.canModify(principal.userId, #id)")
    @CacheEvict(value = "museumSearch", allEntries = true)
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
    @CacheEvict(value = "museumSearch", allEntries = true)
    public Museum createMuseum(final int userId, Museum museum, List<Integer> exhibitIds) {
        ApplicationUser applicationUser = applicationUserJpaRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User #" + userId + " not found"));

        museum.setOwner(applicationUser);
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
    @PreAuthorize("@museumServiceSpringDataImpl.canModify(principal.userId, #id)")
    @CacheEvict(value = "museumSearch", allEntries = true)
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
    @Override
    public boolean canModify(final int userId, final int museumId) {
        ApplicationUser applicationUser = applicationUserJpaRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User #" + userId + " not found"));

        if (applicationUser.getRole() == Role.ADMIN) {
            return true;
        }

        Museum museum = museumJpaRepository.findById(museumId)
                .orElseThrow(() -> NotFoundException.forMuseum(museumId));

        return museum.getOwner() != null && museum.getOwner().getId().equals(userId);
    }

    @Override
    @Cacheable("museumSearch")
    public List<Museum> searchMuseums(String text) {
        LOGGER.info("Searching for {}", text);
        return museumJpaRepository.findByNameContainingIgnoreCase(text);
    }

    @Override
    @Async
    @CacheEvict(value = "museumSearch", allEntries = true)
    public void importMuseum(final InputStream inputStream) {
        final Scanner scanner = new Scanner(inputStream);
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        while (scanner.hasNextLine()) {
            final String line = scanner.nextLine();
            if (line.startsWith("#") || line.trim().isEmpty()) {
                continue;
            }
            final String[] parts = line.split(";");
            if (parts.length != 7) {
                continue;
            }
            final Museum museum = new Museum();
            museum.setName(parts[0]);
            museum.setLocation(parts[1]);
            museum.setEstablishedDate(LocalDate.parse(parts[2]));
            museum.setVisitorCapacity(Integer.parseInt(parts[3]));
            museum.setRating(Double.parseDouble(parts[4]));
            museum.setPublic(Boolean.parseBoolean(parts[5]));
            museum.setType(MuseumType.valueOf(parts[6]));
            museumJpaRepository.save(museum);
        }
    }
}
