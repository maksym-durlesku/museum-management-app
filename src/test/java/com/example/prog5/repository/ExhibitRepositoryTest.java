package com.example.prog5.repository;

import com.example.prog5.TestHelper;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.ExhibitMuseum;
import com.example.prog5.domain.Museum;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class ExhibitRepositoryTest {

    @Autowired
    private ExhibitJpaRepository exhibitJpaRepository;

    @Autowired
    private ExhibitMuseumJpaRepository exhibitMuseumJpaRepository;

    @Autowired
    private TestHelper testHelper;

    @Test
    void findExhibitWithMuseums() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        // Act
        Exhibit found = exhibitJpaRepository.findByIdWithMuseums(exhibit.getExhibitID())
                .orElseThrow();

        // Assert
        assertEquals(exhibit.getExhibitID(), found.getExhibitID());
        assertEquals("Mona Lisa", found.getTitle());
        assertEquals(1, found.getExhibitMuseums().size());
    }

    @Test
    void deleteExhibitAlsoDeletesRelations() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        assertEquals(1, exhibitMuseumJpaRepository.findAll().size());

        // Act
        exhibitMuseumJpaRepository.deleteByExhibit_ExhibitID(exhibit.getExhibitID());
        exhibitJpaRepository.deleteById(exhibit.getExhibitID());

        // Assert
        assertFalse(exhibitJpaRepository.existsById(exhibit.getExhibitID()));
        assertEquals(0, exhibitMuseumJpaRepository.findAll().size());
    }

    @Test
    void dontAllowDuplicateExhibitMuseumRelation() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        ExhibitMuseum duplicate = new ExhibitMuseum();
        duplicate.setExhibit(exhibit);
        duplicate.setMuseum(museum);

        // Act & Assert
        assertThrows(DataIntegrityViolationException.class, () ->
                exhibitMuseumJpaRepository.save(duplicate)
        );
    }

    @Test
    void dontAllowExhibitWithoutTitle() {
        // Arrange
        Exhibit exhibit = new Exhibit();
        exhibit.setTitle(null);

        // Act & Assert
        assertThrows(DataIntegrityViolationException.class, () ->
                exhibitJpaRepository.save(exhibit)
        );
    }

    @Test
    void exhibitMuseumsAreLazyLoaded() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        // Act
        Exhibit found = exhibitJpaRepository.findById(exhibit.getExhibitID())
                .orElseThrow();

        // Assert
        assertFalse(Hibernate.isInitialized(found.getExhibitMuseums()),
                "ExhibitMuseums should NOT be loaded (LAZY)");
    }

    @Test
    void exhibitMuseumsAreLoadedWithJoinFetch() {
        // Arrange
        Museum museum = testHelper.museum("Louvre");
        Exhibit exhibit = testHelper.exhibit("Mona Lisa", museum);

        // Act
        Exhibit found = exhibitJpaRepository.findByIdWithMuseums(exhibit.getExhibitID())
                .orElseThrow();

        // Assert
        assertTrue(Hibernate.isInitialized(found.getExhibitMuseums()),
                "ExhibitMuseums SHOULD be loaded (JOIN FETCH)");
    }

    @AfterEach
    void cleanup() {
        testHelper.cleanup();
    }
}