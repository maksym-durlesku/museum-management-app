package com.example.prog5.service;

import com.example.prog5.TestHelper;
import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.MuseumJpaRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;

import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class MuseumServiceTest {

    @Autowired
    private MuseumServiceSpringDataImpl museumService;

    @Autowired
    private TestHelper testHelper;

    @Autowired
    private MuseumJpaRepository museumJpaRepository;

    @BeforeEach
    void setupUsers() {
        testHelper.admin("Admin", "admin@test.com");
        testHelper.user("User One", "user1@test.com");
        testHelper.user("User Two", "user2@test.com");
    }

    @Test
    @WithUserDetails(
            value = "user1@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void ownerCanDeleteMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        museumService.deleteMuseum(museum.getMuseumID());

        // Assert
        assertFalse(museumJpaRepository.findById(museum.getMuseumID())
                        .isPresent());
    }

    @Test
    @WithUserDetails(
            value = "user2@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void anotherUserCannotDeleteMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Assert
        assertThrows(AccessDeniedException.class, () -> museumService.deleteMuseum(museum.getMuseumID()));
    }

    @Test
    @WithUserDetails(
            value = "admin@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void adminCanDeleteAnyMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        museumService.deleteMuseum(museum.getMuseumID());

        // Assert
        assertFalse(museumJpaRepository.findById(museum.getMuseumID())
                .isPresent());
    }

    @Test
    void anonymousCannotDeleteMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Assert
        assertThrows(IllegalArgumentException.class, () -> museumService.deleteMuseum(museum.getMuseumID()));
    }

    @Test
    @WithUserDetails(
            value = "user1@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void ownerCanUpdateMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        final Museum updatedMuseum = new Museum();
        updatedMuseum.setName("Updated Museum");
        updatedMuseum.setLocation("Berlin");
        updatedMuseum.setVisitorCapacity(999);
        updatedMuseum.setRating(5.0);
        updatedMuseum.setType(MuseumType.ART);
        updatedMuseum.setPublic(true);
        updatedMuseum.setImageFileName("updated.jpg");

        // Act
        museumService.update(museum.getMuseumID(), updatedMuseum);

        // Assert
        final Museum saved = museumJpaRepository.findById(museum.getMuseumID())
                        .orElseThrow();

        assertEquals("Updated Museum", saved.getName());
    }

    @Test
    @WithUserDetails(
            value = "user2@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void anotherUserCannotUpdateMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        final Museum updatedMuseum = new Museum();
        updatedMuseum.setName("Hacked Museum");

        // Assert
        assertThrows(AccessDeniedException.class, () -> museumService.update(museum.getMuseumID(), updatedMuseum));
    }

    @Test
    @WithUserDetails(
            value = "admin@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void adminCanUpdateAnyMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        final Museum updatedMuseum = new Museum();
        updatedMuseum.setName("Admin Updated");
        updatedMuseum.setLocation("Madrid");
        updatedMuseum.setVisitorCapacity(777);
        updatedMuseum.setRating(4.8);
        updatedMuseum.setType(MuseumType.ART);
        updatedMuseum.setPublic(true);
        updatedMuseum.setImageFileName("admin.jpg");

        // Act
        museumService.update(museum.getMuseumID(), updatedMuseum);

        // Assert
        final Museum saved = museumJpaRepository.findById(museum.getMuseumID())
                        .orElseThrow();

        assertEquals("Admin Updated", saved.getName());
    }

    @Test
    void anonymousCannotUpdateMuseum() {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        final Museum updatedMuseum = new Museum();
        updatedMuseum.setName("Anonymous Update");

        // Assert
        assertThrows(IllegalArgumentException.class, () -> museumService.update(museum.getMuseumID(), updatedMuseum));
    }

    @AfterEach
    void cleanup() {
        testHelper.cleanup();
    }
}