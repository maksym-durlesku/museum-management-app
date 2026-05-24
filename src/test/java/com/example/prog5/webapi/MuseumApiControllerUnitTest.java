package com.example.prog5.webapi;

import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.security.CustomUser;
import com.example.prog5.service.interfaces.museum.MuseumAnalyticsService;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import com.example.prog5.webapi.dto.AddMuseumDto;
import com.example.prog5.webapi.dto.MuseumDto;
import com.example.prog5.webapi.dto.MuseumMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@SpringBootTest
@ActiveProfiles("test")
class MuseumApiControllerUnitTest {

    @Autowired
    private MuseumApiController sut;

    @MockitoBean
    private MuseumQueryService museumQueryService;

    @MockitoBean
    private MuseumCommandService museumCommandService;

    @MockitoBean
    private MuseumAnalyticsService museumAnalyticsService;

    @MockitoBean
    private MuseumMapper museumMapper;

    @Test
    void add() {
        // Arrange
        final Museum museum = new Museum();
        museum.setMuseumID(999);
        museum.setName("Louvre");
        museum.setLocation("Paris");

        final MuseumDto museumDto = new MuseumDto(
                999,
                "Louvre",
                "Paris",
                1000,
                4.5,
                MuseumType.ART,
                true,
                null
        );

        given(museumMapper.map(any(AddMuseumDto.class))).willReturn(new Museum());
        given(museumCommandService.createMuseum(
                eq(9),
                any(Museum.class),
                eq(List.of())
        )).willReturn(museum);

        given(museumMapper.map(museum)).willReturn(museumDto);
        final CustomUser customUser = createCustomUser(9);
        final AddMuseumDto dto = new AddMuseumDto(
                "Louvre",
                "Paris",
                null,
                1000,
                4.5,
                MuseumType.ART,
                true,
                null,
                List.of()
        );

        // Act
        final ResponseEntity<MuseumDto> response = sut.add(customUser, dto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        assertNotNull(response.getBody());
        assertEquals(999, response.getBody().id());
        assertEquals("Louvre", response.getBody().name());
        assertEquals("Paris", response.getBody().location());

        verify(museumCommandService).createMuseum(
                eq(9),
                any(Museum.class),
                eq(List.of())
        );

        verify(museumMapper).map(dto);
        verify(museumMapper).map(museum);
    }

    @Test
    void add_withExhibitIds() {
        // Arrange
        final List<Integer> exhibitIds = List.of(1, 2, 3);

        final AddMuseumDto dto = new AddMuseumDto(
                "British Museum",
                "London",
                null,
                500,
                4.8,
                MuseumType.HISTORY,
                true,
                null,
                exhibitIds
        );

        given(museumMapper.map(any(AddMuseumDto.class)))
                .willReturn(new Museum());

        given(museumCommandService.createMuseum(
                eq(9),
                any(Museum.class),
                eq(exhibitIds)
        )).willReturn(new Museum());

        final CustomUser customUser = createCustomUser(9);

        // Act
        sut.add(customUser, dto);

        // Assert
        verify(museumCommandService).createMuseum(
                eq(9),
                any(Museum.class),
                eq(exhibitIds)
        );
    }

    @Test
    void add_whenMuseumCreationFails() {
        // Arrange
        given(museumMapper.map(any(AddMuseumDto.class))).willReturn(new Museum());
        given(museumCommandService.createMuseum(
                eq(9),
                any(Museum.class),
                eq(List.of())
        )).willThrow(new IllegalArgumentException("Museum creation failed"));

        final CustomUser customUser = createCustomUser(9);
        final AddMuseumDto dto = new AddMuseumDto(
                "Louvre",
                "Paris",
                null,
                1000,
                4.5,
                MuseumType.ART,
                true,
                null,
                List.of()
        );

        // Act
        final Exception exception = assertThrows(IllegalArgumentException.class, () -> sut.add(customUser, dto));

        // Assert
        assertEquals("Museum creation failed", exception.getMessage());

        verify(museumCommandService).createMuseum(
                eq(9),
                any(Museum.class),
                eq(List.of())
        );
    }

    private static CustomUser createCustomUser(final int userId) {
        final ApplicationUser user = new ApplicationUser();
        user.setId(userId);
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole(com.example.prog5.domain.enums.Role.ADMIN);

        return CustomUser.forApplicationUser(user);
    }
}