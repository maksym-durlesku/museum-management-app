package com.example.prog5.webapi;

import com.example.prog5.domain.Museum;
import com.example.prog5.domain.exception.NotFoundException;
import com.example.prog5.security.CustomUser;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import com.example.prog5.webapi.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/museums")
@CrossOrigin(origins = "http://localhost:9000")
public class MuseumApiController {

    private final MuseumQueryService museumQueryService;
    private final MuseumCommandService museumCommandService;
    private final MuseumMapper museumMapper;

    public MuseumApiController(MuseumQueryService museumQueryService,
                               MuseumCommandService museumCommandService,
                               MuseumMapper museumMapper) {
        this.museumQueryService = museumQueryService;
        this.museumCommandService = museumCommandService;
        this.museumMapper = museumMapper;
    }

    @GetMapping("/{id}/exhibits")
    public ResponseEntity<List<ExhibitDto>> getExhibits(@PathVariable final int id) {
        return ResponseEntity.ok(
                museumQueryService.getExhibitsForMuseum(id)
                        .stream()
                        .map(ExhibitDto::fromExhibit)
                        .toList()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMuseum(@PathVariable final int id) {
        museumCommandService.deleteMuseum(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<MuseumDto> add(@AuthenticationPrincipal final CustomUser currentUser,
                                         @RequestBody @Valid AddMuseumDto addMuseumDto) {
        Museum museum = museumMapper.map(addMuseumDto);
        Museum saved = museumCommandService.createMuseum(
                currentUser.getUserId(),
                museum,
                addMuseumDto.exhibitIds()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(museumMapper.map(saved));
    }

//    //Opportunity to add Museum for normal users(week 10)
//    @PostMapping
//    public ResponseEntity<MuseumDto> add(
//            @RequestBody @Valid AddMuseumDto addMuseumDto
//    ) {
//        Museum museum = museumMapper.map(addMuseumDto);
//
//        Museum saved = museumCommandService.createMuseum(
//                1,
//                museum,
//                addMuseumDto.exhibitIds()
//        );
//
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(museumMapper.map(saved));
//    }

    @PatchMapping("/{id}")
    public ResponseEntity<MuseumDto> update(@PathVariable int id,
                                            @RequestBody @Valid UpdateMuseumDto dto) {
        Museum existing = museumQueryService.getMuseumById(id);
        if (existing == null) {
            throw NotFoundException.forMuseum(id);
        }
        museumMapper.update(existing, dto);
        Museum saved = museumCommandService.update(id, existing);
        return ResponseEntity.ok(museumMapper.map(saved));
    }

    @GetMapping("/search")
    public ResponseEntity<List<MuseumDto>> searchMuseums(
            @RequestParam String text
    ) {
        return ResponseEntity.ok(
                museumQueryService.searchMuseums(text)
                        .stream()
                        .map(museumMapper::map)
                        .toList()
        );
    }
}
