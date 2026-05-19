package com.example.prog5.webapi;

import com.example.prog5.TestHelper;
import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.repository.MuseumJpaRepository;
import com.jayway.jsonpath.JsonPath;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import org.springframework.http.MediaType;

import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MuseumApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    @Autowired
    private MuseumJpaRepository museumJpaRepository;

    @BeforeEach
    void setupUsers() {
        testHelper.admin("Admin", "admin@test.com");
        testHelper.user("User", "user@test.com");
        testHelper.user("User One", "user1@test.com");
        testHelper.user("User Two", "user2@test.com");
    }

    @Test
    void searchMuseums() throws Exception {

        // Arrange
        testHelper.museum("Louvre");
        testHelper.museum("British Museum");

        // Act
        final ResultActions result = mockMvc.perform(get("/api/museums/search?text=lou"));

        // Assert
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Louvre"))
                .andExpect(jsonPath("$[*].name", contains("Louvre")));
    }

    @Test
    @WithUserDetails(
            value = "user@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void addMuseum() throws Exception {

        // Act
        final ResultActions result = mockMvc.perform(post("/api/museums")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Metropolitan Museum",
                        "location": "New York",
                        "establishedDate": "2000-01-01",
                        "visitorCapacity": 1000,
                        "rating": 4.9,
                        "type": "ART",
                        "isPublic": true,
                        "imageFileName": "museum.jpg",
                        "exhibitIds": []
                    }
                    """));

        // Assert
        result.andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Metropolitan Museum"))
                .andExpect(jsonPath("$.location").value("New York"))
                .andExpect(jsonPath("$.visitorCapacity").value(1000))
                .andExpect(jsonPath("$.rating").value(4.9))
                .andExpect(jsonPath("$.type").value("ART"))
                .andExpect(jsonPath("$.imageFileName").value("museum.jpg"));

        final int museumId = JsonPath.read(
                result.andReturn()
                        .getResponse()
                        .getContentAsString(),
                "$.id"
        );

        final Museum museum = museumJpaRepository.findById(museumId).orElseThrow();
        assertEquals("Metropolitan Museum", museum.getName());
        assertEquals("New York", museum.getLocation());
        assertEquals(1000, museum.getVisitorCapacity());
        assertEquals(4.9, museum.getRating());
        assertEquals(MuseumType.ART, museum.getType());
    }

    @Test
    void addMuseumWhenNotLoggedIn() throws Exception {

        // Act
        final ResultActions result = mockMvc.perform(post("/api/museums")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                    "name": "Anonymous Museum",
                    "location": "Paris",
                    "establishedDate": "2000-01-01",
                    "visitorCapacity": 500,
                    "rating": 4.5,
                    "type": "HISTORY",
                    "isPublic": true,
                    "imageFileName": "museum.jpg",
                    "exhibitIds": []
                }
                """));

        // Assert
        result.andExpect(status().isUnauthorized());
    }

    @Test
    @WithUserDetails(
            value = "user@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void removeMuseum() throws Exception {

        // Arrange
        final ApplicationUser user = testHelper.getUserByEmail("user@test.com");
        final Museum museum = testHelper.museum("Louvre", user);

        // Act
        final ResultActions result = mockMvc.perform(delete("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
        );

        // Assert
        result.andExpect(status().isNoContent());
        assertFalse(museumJpaRepository.findById(museum.getMuseumID()).isPresent());
    }

    @Test
    void cannotRemoveMuseumWhenNotLoggedIn() throws Exception {

        // Arrange
        final ApplicationUser user = testHelper.getUserByEmail("user@test.com");
        final Museum museum = testHelper.museum("Louvre", user);

        // Act
        final ResultActions result = mockMvc.perform(delete("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
        );

        // Assert
        result.andExpect(status().isUnauthorized());
    }

    @Test
    @WithUserDetails(
            value = "user2@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void cannotRemoveMuseumOfAnotherUser() throws Exception {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        final ResultActions result = mockMvc.perform(delete("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
        );

        // Assert
        result.andExpect(status().isForbidden());
        assertTrue(museumJpaRepository.findById(museum.getMuseumID()).isPresent());
    }

    @Test
    @WithUserDetails(
            value = "admin@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void removeAnyMuseumAsAdmin() throws Exception {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        final ResultActions result = mockMvc.perform(delete("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
        );

        // Assert
        result.andExpect(status().isNoContent());
        assertFalse(museumJpaRepository.findById(museum.getMuseumID()).isPresent());
    }

    @Test
    @WithUserDetails(
            value = "user@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void updateMuseum() throws Exception {

        // Arrange
        final ApplicationUser user = testHelper.getUserByEmail("user@test.com");
        final Museum museum = testHelper.museum("Louvre", user);

        // Act
        final ResultActions result = mockMvc.perform(
                patch("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "name": "Updated Museum",
                            "location": "Berlin",
                            "visitorCapacity": 999,
                            "rating": 5.0,
                            "type": "ART",
                            "isPublic": true,
                            "imageFileName": "updated.jpg"
                        }
                        """)
        );

        // Assert
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Museum"))
                .andExpect(jsonPath("$.location").value("Berlin"));

        final Museum updatedMuseum =
                museumJpaRepository.findById(museum.getMuseumID())
                        .orElseThrow();

        assertEquals("Updated Museum", updatedMuseum.getName());
        assertEquals("Berlin", updatedMuseum.getLocation());
        assertEquals(999, updatedMuseum.getVisitorCapacity());
    }

    @Test
    @WithUserDetails(
            value = "user2@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void cannotUpdateMuseumOfAnotherUser() throws Exception {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        final ResultActions result = mockMvc.perform(
                patch("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "name": "Hacked Museum",
                            "location": "Hack City",
                            "visitorCapacity": 999,
                            "rating": 5.0,
                            "type": "ART",
                            "isPublic": true,
                            "imageFileName": "hack.jpg"
                        }
                        """)
        );

        // Assert
        result.andExpect(status().isForbidden());
    }

    @Test
    void cannotUpdateMuseumWhenNotLoggedIn() throws Exception {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        final ResultActions result = mockMvc.perform(
                patch("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "name": "Anonymous Update",
                            "location": "Paris",
                            "visitorCapacity": 999,
                            "rating": 5.0,
                            "type": "ART",
                            "isPublic": true,
                            "imageFileName": "anon.jpg"
                        }
                        """)
        );

        // Assert
        result.andExpect(status().isUnauthorized());
    }

    @Test
    @WithUserDetails(
            value = "admin@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void updateAnyMuseumAsAdmin() throws Exception {

        // Arrange
        final ApplicationUser owner = testHelper.getUserByEmail("user1@test.com");
        final Museum museum = testHelper.museum("Louvre", owner);

        // Act
        final ResultActions result = mockMvc.perform(
                patch("/api/museums/{id}", museum.getMuseumID())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "name": "Admin Updated",
                            "location": "Berlin",
                            "visitorCapacity": 777,
                            "rating": 4.8,
                            "type": "HISTORY",
                            "isPublic": true,
                            "imageFileName": "admin.jpg"
                        }
                        """)
        );

        // Assert
        result.andExpect(status().isOk());

        final Museum updatedMuseum =
                museumJpaRepository.findById(museum.getMuseumID())
                        .orElseThrow();

        assertEquals("Admin Updated", updatedMuseum.getName());
    }



    @AfterEach
    void cleanup() {
        testHelper.cleanup();
    }
}