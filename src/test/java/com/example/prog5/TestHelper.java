package com.example.prog5;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TestHelper {

    @Autowired
    private MuseumJpaRepository museumJpaRepository;

    @Autowired
    private ExhibitJpaRepository exhibitJpaRepository;

    @Autowired
    private ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;


    public Museum museum(String name) {
        Museum museum = new Museum();

        museum.setName(name);
        museum.setLocation("Test location");
        museum.setEstablishedDate(LocalDate.of(2000, 1, 1));
        museum.setVisitorCapacity(100);
        museum.setRating(4.5);
        museum.setType(MuseumType.HISTORY);
        museum.setPublic(true);

        museumJpaRepository.save(museum);
        return museum;
    }


    public Exhibit exhibit(String title) {
        Exhibit exhibit = new Exhibit();

        exhibit.setTitle(title);
        exhibit.setDescription("Test description");
        exhibit.setCreationDate(LocalDate.now());
        exhibit.setNumberOfItems(10);
        exhibit.setEstimatedValue(1000);
        exhibit.setCategory(ExhibitCategory.PAINTING);
        exhibit.setOnDisplay(true);

        exhibitJpaRepository.save(exhibit);
        return exhibit;
    }


    public Exhibit exhibit(String title, Museum museum) {
        Exhibit exhibit = exhibit(title);

        ExhibitMuseum link = new ExhibitMuseum();
        link.setExhibit(exhibit);
        link.setMuseum(museum);

        exhibitMuseumJpaRepository.save(link);

        return exhibit;
    }


    public void cleanup() {
        exhibitMuseumJpaRepository.deleteAll();
        exhibitJpaRepository.deleteAll();
        museumJpaRepository.deleteAll();
    }
}