package com.example.prog5.service;

import com.example.prog5.TestHelper;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.repository.ExhibitJpaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ExhibitServiceTest {

    @Autowired
    private ExhibitServiceSpringDataImpl sut;

    @Autowired
    private ExhibitJpaRepository exhibitJpaRepository;

    @Autowired
    private TestHelper testHelper;

    @Test
    void createExhibit() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");

        Exhibit exhibit = new Exhibit();
        exhibit.setTitle("Mona Lisa");

        // Act
        Exhibit created = sut.createExhibit(exhibit, List.of(museum.getMuseumID()));

        // Assert
        Exhibit fromDb = exhibitJpaRepository.findByIdWithMuseums(created.getExhibitID())
                .orElseThrow();

        assertEquals("Mona Lisa", fromDb.getTitle());
        assertEquals(1, fromDb.getExhibitMuseums().size());
    }

    @Test
    void createExhibitWithInvalidMuseum() {
        // Arrange
        Exhibit exhibit = new Exhibit();
        exhibit.setTitle("Mona Lisa");

        // Act & Assert
        assertThrows(NotFoundException.class, () ->
                sut.createExhibit(exhibit, List.of(999))
        );
    }

    @Test
    void deleteExhibit() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        // Act
        sut.deleteExhibit(exhibit.getExhibitID());

        // Assert
        assertFalse(exhibitJpaRepository.existsById(exhibit.getExhibitID()));
    }

    @Test
    void deleteNonExistingExhibit() {
        // Arrange
        int nonExistingId = 999;

        // Act & Assert
        assertThrows(NotFoundException.class, () ->
                sut.deleteExhibit(nonExistingId)
        );
    }

    @Test
    void getExhibitById() {
        // Arrange
        Exhibit exhibit = testHelper.exhibit("Mona Lisa");

        // Act
        Exhibit found = sut.getExhibitById(exhibit.getExhibitID());

        // Assert
        assertEquals(exhibit.getExhibitID(), found.getExhibitID());
    }

    @AfterEach
    void cleanup() {
        testHelper.cleanup();
    }
}