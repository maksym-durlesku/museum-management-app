package com.example.prog5.controller;

import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.service.interfaces.curator.CuratorQueryService;
import com.example.prog5.service.interfaces.museum.MuseumAnalyticsService;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@Controller
@RequestMapping("/museums")
public class MuseumController {

    private static final Logger logger = LoggerFactory.getLogger(MuseumController.class);

    private final MuseumQueryService queryService;
    private final MuseumCommandService commandService;
    private final MuseumAnalyticsService analyticsService;
    private final CuratorQueryService curatorService;

    public MuseumController(MuseumQueryService queryService,
                            MuseumCommandService commandService,
                            MuseumAnalyticsService analyticsService,
                            CuratorQueryService curatorService) {
        this.queryService = queryService;
        this.commandService = commandService;
        this.analyticsService = analyticsService;
        this.curatorService = curatorService;
    }

    @GetMapping("")
    public String listMuseums(@RequestParam(value = "type", required = false) String type,
                              Model model) {

        MuseumType selectedType = null;
        Collection<Museum> museums;

        if (type != null && !type.isEmpty()) {
            selectedType = MuseumType.valueOf(type);
            museums = queryService.getMuseumsByType(selectedType);
        } else {
            museums = queryService.getAllMuseums();
        }

        model.addAttribute("theMuseums", museums);
        model.addAttribute("selectedType", selectedType);
        model.addAttribute("types", MuseumType.values());

        return "allMuseums";
    }

    @GetMapping("/{id}")
    public String getMuseumDetails(@PathVariable int id, Model model) {

        logger.debug("Getting museum details for ID: {}", id);

        Museum museum = queryService.getMuseumById(id);
        if (museum == null) {
            return "redirect:/museums";
        }

        model.addAttribute("museum", museum);
        model.addAttribute("exhibits", queryService.getExhibitsForMuseum(id));
        model.addAttribute("curators", curatorService.getCuratorsByMuseum(id));

        return "museum-details";
    }

    @PostMapping("/{id}/delete")
    public String deleteMuseum(@PathVariable int id) {

        logger.debug("Deleting museum {}", id);
        commandService.deleteMuseum(id);

        return "redirect:/museums";
    }

    @GetMapping("/large")
    public String largeMuseums(@RequestParam("min") int min, Model model) {

        List<Museum> results = analyticsService.getMuseumsWithMoreThan(min);

        model.addAttribute("theMuseums", results);
        model.addAttribute("min", min);
        model.addAttribute("selectedType", null);
        model.addAttribute("types", MuseumType.values());

        return "allMuseums";
    }
}
