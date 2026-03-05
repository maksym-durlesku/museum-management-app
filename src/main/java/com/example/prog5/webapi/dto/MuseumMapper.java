package com.example.prog5.webapi.dto;

import com.example.prog5.domain.Museum;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface MuseumMapper {

    @Mapping(target = "id", source = "museumID")
    MuseumDto map(Museum museum);

    @Mapping(target = "museumID", ignore = true)
    @Mapping(target = "public", source = "isPublic")
    @Mapping(target = "imageUrl", ignore = true)
    Museum map(AddMuseumDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "museumID", ignore = true)
    @Mapping(target = "public", source = "isPublic")
    @Mapping(target = "imageUrl", ignore = true)
    void update(@MappingTarget Museum museum, UpdateMuseumDto dto);
}