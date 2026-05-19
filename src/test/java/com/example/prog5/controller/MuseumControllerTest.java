package com.example.prog5.controller;

import com.example.prog5.TestHelper;
import com.example.prog5.controller.viewmodel.MuseumDetailsViewModel;
import com.example.prog5.controller.viewmodel.MuseumListItemViewModel;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class MuseumControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    @BeforeEach
    void setupUsers() {
        testHelper.admin("Admin", "admin@test.com");
        testHelper.user("User", "user@test.com");
    }

    @Test
    void listMuseums() throws Exception {

        // Arrange
        final Museum museum = testHelper.museum("Louvre");

        // Act
        final ResultActions result = mockMvc.perform(get("/museums"));

        // Assert
        result.andExpect(view().name("allMuseums"))
                .andExpect(model().attribute("theMuseums", instanceOf(List.class)));

        final List<MuseumListItemViewModel> museums =
                (List<MuseumListItemViewModel>) result.andReturn()
                        .getModelAndView()
                        .getModel()
                        .get("theMuseums");

        assertEquals(1, museums.size());

        final MuseumListItemViewModel museumViewModel = museums.getFirst();

        assertEquals(museum.getMuseumID(), museumViewModel.id());
        assertEquals("Louvre", museumViewModel.name());
        assertEquals("Test location", museumViewModel.location());
        assertEquals(4.5, museumViewModel.rating());
        assertEquals(MuseumType.HISTORY, museumViewModel.type());
    }

    @Test
    void getMuseumDetails() throws Exception {

        // Arrange
        final Museum museum = testHelper.museum("Louvre");

        // Act
        final ResultActions result = mockMvc.perform( get("/museums/{id}", museum.getMuseumID()));

        // Assert
        result.andExpect(status().isOk())
                .andExpect(view().name("museum-details"))
                .andExpect(model().attributeExists("museum"))
                .andExpect(model().attributeExists("exhibits"))
                .andExpect(model().attributeExists("curators"));

        final MuseumDetailsViewModel museumViewModel =
                (MuseumDetailsViewModel) result.andReturn()
                        .getModelAndView()
                        .getModel()
                        .get("museum");

        assertEquals(museum.getMuseumID(), museumViewModel.id());
        assertEquals("Louvre", museumViewModel.name());
        assertEquals("Test location", museumViewModel.location());
        assertEquals(4.5, museumViewModel.rating());
        assertEquals(MuseumType.HISTORY, museumViewModel.type());
    }

    @Test
    @WithUserDetails(
            value = "admin@test.com",
            setupBefore = TestExecutionEvent.TEST_EXECUTION
    )
    void createAsAuthenticatedUser() throws Exception {

        // Act
        final ResultActions response = mockMvc.perform(post("/museums/add")
                .with(csrf())
                .param("name", "British Museum")
                .param("location", "London")
                .param("visitorCapacity", "500")
                .param("rating", "4.8")
                .param("type", "HISTORY")
                .param("establishedDate", "2000-01-01")
                .param("isPublic", "true")
                .param("imageFileName", "museum.jpg"));

        // Assert
        response.andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("/museums/*"));
    }

    @Test
    void createAsAnonymousUser() throws Exception {

        // Act
        final ResultActions response = mockMvc.perform(post("/museums/add")
                .with(csrf())
                .param("name", "British Museum")
                .param("location", "London")
                .param("visitorCapacity", "500")
                .param("rating", "4.8")
                .param("type", "HISTORY")
                .param("establishedDate", "2000-01-01")
                .param("isPublic", "true")
                .param("imageFileName", "museum.jpg"));

        // Assert
        response.andExpect(status().is3xxRedirection());
    }

    @AfterEach
    void cleanup() {
        testHelper.cleanup();
    }
}