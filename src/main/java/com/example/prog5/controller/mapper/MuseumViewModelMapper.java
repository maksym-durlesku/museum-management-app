package com.example.prog5.controller.mapper;

import com.example.prog5.domain.Museum;
import com.example.prog5.controller.viewmodel.MuseumViewModel;
import org.springframework.stereotype.Component;

@Component
public class MuseumViewModelMapper {

    public Museum toEntity(MuseumViewModel vm) {

        Museum museum = new Museum();

        museum.setName(vm.getName());
        museum.setLocation(vm.getLocation());
        museum.setEstablishedDate(vm.getEstablishedDate());
        museum.setVisitorCapacity(vm.getVisitorCapacity());
        museum.setRating(vm.getRating());
        museum.setType(vm.getType());
        museum.setImageFileName(vm.getImageFileName());

        museum.setPublic(Boolean.TRUE.equals(vm.getIsPublic()));

        return museum;
    }
}