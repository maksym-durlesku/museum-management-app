package com.example.prog5;

import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.domain.enums.Role;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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

    @Autowired
    private ApplicationUserJpaRepository applicationUserJpaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Museum museum(String name) {
        Museum museum = new Museum();

        museum.setName(name);
        museum.setLocation("Test location");
        museum.setEstablishedDate(LocalDate.of(2000, 1, 1));
        museum.setVisitorCapacity(100);
        museum.setRating(4.5);
        museum.setType(MuseumType.HISTORY);
        museum.setPublic(true);
        museum.setImageFileName("test.jpg");

        museumJpaRepository.save(museum);

        return museum;
    }

    public Museum museum(String name, ApplicationUser owner) {
        Museum museum = new Museum();

        museum.setName(name);
        museum.setLocation("Test location");
        museum.setEstablishedDate(LocalDate.of(2000, 1, 1));
        museum.setVisitorCapacity(100);
        museum.setRating(4.5);
        museum.setType(MuseumType.HISTORY);
        museum.setPublic(true);
        museum.setImageFileName("test.jpg");
        museum.setOwner(owner);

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

    public ApplicationUser admin(String name, String email) {
        ApplicationUser user = new ApplicationUser();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("test"));
        user.setRole(Role.ADMIN);

        applicationUserJpaRepository.save(user);

        return user;
    }

    public ApplicationUser user(String name, String email) {
        ApplicationUser user = new ApplicationUser();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("test"));
        user.setRole(Role.USER);

        applicationUserJpaRepository.save(user);

        return user;
    }

    public ApplicationUser getUserByEmail(String email) {
        return applicationUserJpaRepository.findByEmail(email)
                .orElseThrow();
    }

    public void cleanup() {
        exhibitMuseumJpaRepository.deleteAll();
        exhibitJpaRepository.deleteAll();
        museumJpaRepository.deleteAll();
        applicationUserJpaRepository.deleteAll();
    }
}