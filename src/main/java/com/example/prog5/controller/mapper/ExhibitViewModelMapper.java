package com.example.prog5.controller.mapper;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.controller.viewmodel.ExhibitViewModel;
import org.springframework.stereotype.Component;

@Component
public class ExhibitViewModelMapper {

    public Exhibit toEntity(ExhibitViewModel vm) {

        Exhibit exhibit = new Exhibit();

        exhibit.setTitle(vm.getTitle());
        exhibit.setDescription(vm.getDescription());
        exhibit.setCreationDate(vm.getCreationDate());
        exhibit.setNumberOfItems(vm.getNumberOfItems());
        exhibit.setEstimatedValue(vm.getEstimatedValue());
        exhibit.setCategory(vm.getCategory());
        exhibit.setImageFileName(vm.getImageFileName());

        exhibit.setOnDisplay(Boolean.TRUE.equals(vm.getOnDisplay()));

        return exhibit;
    }
}