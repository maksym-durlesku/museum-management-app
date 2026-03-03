package com.example.prog5.webapi;

import com.example.prog5.service.MuseumServiceSpringDataImpl;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import com.example.prog5.webapi.dto.ExhibitDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/museums")
public class MuseumApiController {

    private final MuseumQueryService museumQueryService;
    private final MuseumCommandService museumCommandService;

    public MuseumApiController(MuseumQueryService museumQueryService, MuseumCommandService museumCommandService) {
        this.museumQueryService = museumQueryService;
        this.museumCommandService = museumCommandService;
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
}
