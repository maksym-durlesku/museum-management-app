package com.example.prog5.controller;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.service.interfaces.exhibit.ExhibitCommandService;
import com.example.prog5.service.interfaces.exhibit.ExhibitQueryService;
import com.example.prog5.service.interfaces.exhibit.ExhibitSearchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Controller
@RequestMapping("/exhibits")
public class ExhibitController {

    private static final Logger logger = LoggerFactory.getLogger(ExhibitController.class);

    private final ExhibitQueryService queryService;
    private final ExhibitCommandService commandService;
    private final ExhibitSearchService searchService;

    public ExhibitController(ExhibitQueryService queryService,
                             ExhibitCommandService commandService,
                             ExhibitSearchService searchService) {
        this.queryService = queryService;
        this.commandService = commandService;
        this.searchService = searchService;
    }

    @GetMapping("")
    public String listExhibits(@RequestParam(value = "category", required = false) ExhibitCategory category,
                               Model model) {

        logger.debug("Listing exhibits, filter category = {}", category);

        Collection<Exhibit> exhibits = (category == null)
                ? queryService.getAllExhibits()
                : queryService.getExhibitsByCategory(category);

        model.addAttribute("theExhibits", exhibits);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", ExhibitCategory.values());

        return "allExhibits";
    }

    @GetMapping("/{id}")
    public String getExhibitDetails(@PathVariable int id, Model model) {

        logger.debug("Getting exhibit details for ID: {}", id);

        Exhibit exhibit = queryService.getExhibitById(id);
        if (exhibit == null) {
            logger.warn("Exhibit not found with ID: {}", id);
            return "redirect:/exhibits";
        }

        model.addAttribute("exhibit", exhibit);
        model.addAttribute("museums", queryService.getMuseumsForExhibit(id));

        return "exhibit-details";
    }

    @PostMapping("/{id}/delete")
    public String deleteExhibit(@PathVariable int id) {

        logger.debug("Deleting exhibit {}", id);
        commandService.deleteExhibit(id);

        return "redirect:/exhibits";
    }

    @GetMapping("/search")
    public String searchByTitle(@RequestParam String text, Model model) {

        model.addAttribute("theExhibits", searchService.findByTitleContainingIgnoreCase(text));
        model.addAttribute("searchText", text);
        model.addAttribute("selectedCategory", null);
        model.addAttribute("categories", ExhibitCategory.values()); // чтобы dropdown не пропал

        return "allExhibits";
    }

    @GetMapping("/expensive")
    public String getExpensiveExhibits(@RequestParam int min, Model model) {

        model.addAttribute("theExhibits", searchService.findByEstimatedValueGreaterThan(min));
        model.addAttribute("minValue", min);
        model.addAttribute("selectedCategory", null);
        model.addAttribute("categories", ExhibitCategory.values()); // чтобы dropdown не пропал

        return "allExhibits";
    }
}
