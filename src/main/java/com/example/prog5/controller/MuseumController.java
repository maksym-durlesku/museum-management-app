package com.example.prog5.controller;

import com.example.prog5.controller.mapper.MuseumViewModelMapper;
import com.example.prog5.controller.viewmodel.MuseumDetailsViewModel;
import com.example.prog5.controller.viewmodel.MuseumListItemViewModel;
import com.example.prog5.controller.viewmodel.MuseumViewModel;
import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import com.example.prog5.security.CustomUser;
import com.example.prog5.service.interfaces.curator.CuratorQueryService;
import com.example.prog5.service.interfaces.exhibit.ExhibitQueryService;
import com.example.prog5.service.interfaces.museum.MuseumAnalyticsService;
import com.example.prog5.service.interfaces.museum.MuseumCommandService;
import com.example.prog5.service.interfaces.museum.MuseumQueryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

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
    private final ExhibitQueryService exhibitQueryService;
    private final MuseumViewModelMapper museumMapper;

    public MuseumController(MuseumQueryService queryService,
                            MuseumCommandService commandService,
                            MuseumAnalyticsService analyticsService,
                            CuratorQueryService curatorService,
                            ExhibitQueryService exhibitQueryService,
                            MuseumViewModelMapper museumMapper) {
        this.queryService = queryService;
        this.commandService = commandService;
        this.analyticsService = analyticsService;
        this.curatorService = curatorService;
        this.exhibitQueryService = exhibitQueryService;
        this.museumMapper = museumMapper;
    }

    @GetMapping("")
    public String listMuseums(@RequestParam(value = "type", required = false) MuseumType type,
                              @AuthenticationPrincipal final CustomUser currentUser,
                              Model model) {

        Collection<Museum> museums;
        if (type == null) {
            museums = queryService.getAllMuseums();
        } else {
            museums = queryService.getMuseumsByType(type);
        }

        List<MuseumListItemViewModel> museumViewModels = museums.stream()
                .map(museum -> MuseumListItemViewModel.from(
                        museum,
                        currentUser != null && commandService.canModify(currentUser.getUserId(), museum.getMuseumID())
                ))
                .toList();

        model.addAttribute("theMuseums", museumViewModels);
        model.addAttribute("selectedType", type);
        model.addAttribute("types", MuseumType.values());

        return "allMuseums";
    }

    @GetMapping("/{id}")
    public String getMuseumDetails(@PathVariable int id,
                                   @AuthenticationPrincipal final CustomUser currentUser,
                                   Model model) {

        logger.debug("Getting museum details for ID: {}", id);

        Museum museum = queryService.getMuseumById(id);

        boolean canModify = currentUser != null &&
                commandService.canModify(currentUser.getUserId(), id);

        model.addAttribute("museum", MuseumDetailsViewModel.from(museum, canModify));
        model.addAttribute("exhibits", queryService.getExhibitsForMuseum(id));
        model.addAttribute("curators", curatorService.getCuratorsByMuseum(id));

        model.addAttribute("types", MuseumType.values());
        return "museum-details";
    }

    @PostMapping("/{id}/delete")
    public String deleteMuseum(@PathVariable int id) {

        logger.debug("Deleting museum {}", id);
        commandService.deleteMuseum(id);

        return "redirect:/museums";
    }

    @GetMapping("/large")
    public String largeMuseums(@RequestParam("min") int min,
                               @AuthenticationPrincipal final CustomUser currentUser,
                               Model model) {

        List<Museum> results = analyticsService.getMuseumsWithMoreThan(min);

        List<MuseumListItemViewModel> museumViewModels = results.stream()
                .map(museum -> MuseumListItemViewModel.from(
                        museum,
                        currentUser != null && commandService.canModify(currentUser.getUserId(), museum.getMuseumID())
                ))
                .toList();

        model.addAttribute("theMuseums", museumViewModels);
        model.addAttribute("min", min);
        model.addAttribute("selectedType", null);
        model.addAttribute("types", MuseumType.values());

        return "allMuseums";
    }

    @GetMapping("/add")
    public String showAddMuseumForm(Model model) {
        model.addAttribute("museum", new MuseumViewModel());
        model.addAttribute("types", MuseumType.values());
        model.addAttribute("exhibits", exhibitQueryService.getAllExhibits());
        return "add-museum";
    }

    @PostMapping("/add")
    public String addMuseum(@AuthenticationPrincipal final CustomUser currentUser,
                            @Valid @ModelAttribute("museum") MuseumViewModel museumVm,
                            BindingResult bindingResult,
                            @RequestParam(value = "exhibitIds", required = false) List<Integer> exhibitIds,
                            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("types", MuseumType.values());
            model.addAttribute("exhibits", exhibitQueryService.getAllExhibits());
            return "add-museum";
        }

        Museum museumEntity = museumMapper.toEntity(museumVm);
        Museum saved = commandService.createMuseum(currentUser.getUserId(), museumEntity, exhibitIds);

        return "redirect:/museums/" + saved.getMuseumID();
    }

    @PostMapping("/import")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ModelAndView importMuseum(@RequestParam("file") MultipartFile file)
            throws Exception {
        commandService.importMuseum(file.getInputStream());
        final ModelAndView modelAndView = new ModelAndView("museum-import");
        modelAndView.getModel().put("inProgress", true);
        return modelAndView;
    }

    @GetMapping("/import")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ModelAndView importMuseums() {
        final ModelAndView modelAndView = new ModelAndView("museum-import");
        modelAndView.getModel().put("inProgress", false);
        return modelAndView;
    }
}
