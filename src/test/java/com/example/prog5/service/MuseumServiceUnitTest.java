package com.example.prog5.service;

import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import com.example.prog5.repository.ExhibitJpaRepository;
import com.example.prog5.repository.ExhibitMuseumJpaRepository;
import com.example.prog5.repository.MuseumJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MuseumServiceUnitTest {

    private MuseumServiceSpringDataImpl sut;

    private MuseumJpaRepository museumJpaRepository;
    private ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;
    private ExhibitJpaRepository exhibitJpaRepository;
    private ApplicationUserJpaRepository applicationUserJpaRepository;

    @BeforeEach
    void setUp() {
        museumJpaRepository = mock(MuseumJpaRepository.class);
        exhibitMuseumJpaRepository = mock(ExhibitMuseumJpaRepository.class);
        exhibitJpaRepository = mock(ExhibitJpaRepository.class);
        applicationUserJpaRepository = mock(ApplicationUserJpaRepository.class);

        sut = new MuseumServiceSpringDataImpl(
                museumJpaRepository,
                exhibitMuseumJpaRepository,
                exhibitJpaRepository,
                applicationUserJpaRepository
        );
    }

    @Test
    void getMuseumById() {
        // Arrange
        final Museum museum = new Museum();
        given(museumJpaRepository.findByIdWithCurators(12)).willReturn(Optional.of(museum));

        // Act
        final Museum foundMuseum = sut.getMuseumById(12);

        // Assert
        assertEquals(museum, foundMuseum);
    }

    @Test
    void getMuseumById_notFound() {

        // Act
        final Exception e = assertThrows(NotFoundException.class, () -> sut.getMuseumById(12));

        // Assert
        assertEquals("Museum #12 not found", e.getMessage());
    }

    @Test
    void deleteMuseum() {
        // Arrange
        final Museum museum = new Museum();
        given(museumJpaRepository.findById(12)).willReturn(Optional.of(museum));

        // Act
        sut.deleteMuseum(12);

        // Assert
        verify(exhibitMuseumJpaRepository).deleteByMuseum_MuseumID(12);
        verify(museumJpaRepository).delete(museum);
    }

    @Test
    void deleteMuseum_notFound() {

        // Act
        final Exception e = assertThrows(NotFoundException.class, () -> sut.deleteMuseum(12));

        // Assert
        assertEquals("Museum #12 not found", e.getMessage());
    }

    @Test
    void createMuseum() {
        // Arrange
        final ApplicationUser user = new ApplicationUser();
        given(applicationUserJpaRepository.findById(1)).willReturn(Optional.of(user));

        final Museum museum = new Museum();
        museum.setName("Louvre");

        // Act
        sut.createMuseum(1, museum, List.of());

        // Assert
        final ArgumentCaptor<Museum> savedMuseum = ArgumentCaptor.forClass(Museum.class);
        verify(museumJpaRepository).save(savedMuseum.capture());
        assertEquals("Louvre", savedMuseum.getValue().getName());
        assertEquals(user, savedMuseum.getValue().getOwner());
    }

    @Test
    void createMuseum_userNotFound() {
        // Arrange
        final Museum museum = new Museum();

        // Act
        final Exception e = assertThrows(IllegalArgumentException.class, () -> sut.createMuseum(1, museum, List.of()));

        // Assert
        assertEquals("User #1 not found", e.getMessage());
    }

    @Test
    void updateMuseum() {
        // Arrange
        final Museum museum = new Museum();

        museum.setName("Old Name");
        museum.setLocation("Paris");
        museum.setVisitorCapacity(100);
        museum.setRating(4.0);
        museum.setType(MuseumType.HISTORY);

        given(museumJpaRepository.findById(12)).willReturn(Optional.of(museum));

        final Museum updatedMuseum = new Museum();
        updatedMuseum.setName("New Name");
        updatedMuseum.setLocation("Berlin");
        updatedMuseum.setVisitorCapacity(999);
        updatedMuseum.setRating(5.0);
        updatedMuseum.setType(MuseumType.ART);
        updatedMuseum.setPublic(true);
        updatedMuseum.setImageFileName("updated.jpg");

        // Act
        sut.update(12, updatedMuseum);

        // Assert
        assertEquals("New Name", museum.getName());
        assertEquals("Berlin", museum.getLocation());
        assertEquals(999, museum.getVisitorCapacity());
        assertEquals(5.0, museum.getRating());
        assertEquals(MuseumType.ART, museum.getType());

        verify(museumJpaRepository).save(museum);
    }

    @Test
    void updateMuseum_notFound() {
        // Arrange
        final Museum updatedMuseum = new Museum();

        // Act
        final Exception e = assertThrows(NotFoundException.class, () -> sut.update(12, updatedMuseum));

        // Assert
        assertEquals("Museum #12 not found", e.getMessage());
    }


}