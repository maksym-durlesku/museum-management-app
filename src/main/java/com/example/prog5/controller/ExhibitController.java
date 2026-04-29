package com.example.prog5.controller;

import com.example.prog5.controller.mapper.ExhibitViewModelMapper;
import com.example.prog5.controller.viewmodel.ExhibitDetailsViewModel;
import com.example.prog5.controller.viewmodel.ExhibitListItemViewModel;
import com.example.prog5.controller.viewmodel.ExhibitViewModel;
import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;
import com.example.prog5.service.interfaces.exhibit.ExhibitCommandService;
import com.example.prog5.service.interfaces.exhibit.ExhibitQueryService;
import com.example.prog5.service.interfaces.exhibit.ExhibitSearchService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@Controller
@RequestMapping("/exhibits")
public class ExhibitController {

    private static final Logger logger = LoggerFactory.getLogger(ExhibitController.class);

    private final ExhibitQueryService queryService;
    private final ExhibitCommandService commandService;
    private final ExhibitSearchService searchService;
    private final MuseumQueryService museumQueryService;
    private final ExhibitViewModelMapper exhibitMapper;

    public ExhibitController(ExhibitQueryService queryService,
                             ExhibitCommandService commandService,
                             ExhibitSearchService searchService,
                             MuseumQueryService museumQueryService,
                             ExhibitViewModelMapper exhibitMapper) {
        this.queryService = queryService;
        this.commandService = commandService;
        this.searchService = searchService;
        this.museumQueryService = museumQueryService;
        this.exhibitMapper = exhibitMapper;
    }

    @GetMapping("")
    public String listExhibits(@RequestParam(value = "category", required = false) ExhibitCategory category,
                               Model model) {

        logger.debug("Listing exhibits, filter category = {}", category);

        Collection<Exhibit> exhibits;
        if (category == null) {
            exhibits = queryService.getAllExhibits();
        } else {
            exhibits = queryService.getExhibitsByCategory(category);
        }

        List<ExhibitListItemViewModel> exhibitViewModels = exhibits.stream()
                .map(ExhibitListItemViewModel::from)
                .toList();

        model.addAttribute("theExhibits", exhibitViewModels);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", ExhibitCategory.values());

        return "allExhibits";
    }

    @GetMapping("/{id}")
    public String getExhibitDetails(@PathVariable int id, Model model) {

        logger.debug("Getting exhibit details for ID: {}", id);

        Exhibit exhibit = queryService.getExhibitById(id);

        model.addAttribute("exhibit", ExhibitDetailsViewModel.from(exhibit));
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

        List<ExhibitListItemViewModel> exhibitViewModels = searchService.findByTitleContainingIgnoreCase(text)
                .stream()
                .map(ExhibitListItemViewModel::from)
                .toList();

        model.addAttribute("theExhibits", exhibitViewModels);
        model.addAttribute("searchText", text);
        model.addAttribute("selectedCategory", null);
        model.addAttribute("categories", ExhibitCategory.values());

        return "allExhibits";
    }

    @GetMapping("/expensive")
    public String getExpensiveExhibits(@RequestParam int min, Model model) {

        List<ExhibitListItemViewModel> exhibitViewModels = searchService.findByEstimatedValueGreaterThan(min)
                .stream()
                .map(ExhibitListItemViewModel::from)
                .toList();

        model.addAttribute("theExhibits", exhibitViewModels);
        model.addAttribute("minValue", min);
        model.addAttribute("selectedCategory", null);
        model.addAttribute("categories", ExhibitCategory.values());

        return "allExhibits";
    }

    @GetMapping("/add")
    public String showAddExhibitForm(Model model) {
        model.addAttribute("exhibit", new ExhibitViewModel());
        model.addAttribute("categories", ExhibitCategory.values());
        model.addAttribute("museums", museumQueryService.getAllMuseums());
        return "add-exhibit";
    }

    @PostMapping("/add")
    public String addExhibit(@Valid @ModelAttribute("exhibit") ExhibitViewModel exhibitVm,
                             BindingResult bindingResult,
                             @RequestParam(value = "museumIds", required = false) List<Integer> museumIds,
                             Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", ExhibitCategory.values());
            model.addAttribute("museums", museumQueryService.getAllMuseums());
            return "add-exhibit";
        }

        Exhibit exhibitEntity = exhibitMapper.toEntity(exhibitVm);
        Exhibit saved = commandService.createExhibit(exhibitEntity, museumIds);

        return "redirect:/exhibits/" + saved.getExhibitID();
    }
}