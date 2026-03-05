package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.enums.MuseumType;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class MuseumViewModel {

    private Integer museumID;

    @NotEmpty(message = "Museum name is required")
    @Size(min = 2, max = 200, message = "Name must be between 2 and 200 characters")
    private String name;

    @NotEmpty(message = "Location is required")
    @Size(min = 5, max = 300, message = "Location must be between 5 and 300 characters")
    private String location;

    @NotNull(message = "Establishment date is required")
    @Past(message = "Establishment date must be in the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate establishedDate;

    @NotNull(message = "Visitor capacity is required")
    @Min(value = 1, message = "Capacity must be greater than 0")
    private Integer visitorCapacity;

    @NotNull(message = "Rating is required")
    @DecimalMin(value = "0.0", message = "Rating cannot be negative")
    @DecimalMax(value = "5.0", message = "Rating cannot be greater than 5.0")
    private Double rating;

    @NotNull(message = "Please select a museum type")
    private MuseumType type;

    private String imageFileName;

    private Boolean isPublic;

    public MuseumViewModel() {
    }


    public Integer getMuseumID() { return museumID; }
    public void setMuseumID(Integer museumID) { this.museumID = museumID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getEstablishedDate() { return establishedDate; }
    public void setEstablishedDate(LocalDate establishedDate) { this.establishedDate = establishedDate; }

    public Integer getVisitorCapacity() { return visitorCapacity; }
    public void setVisitorCapacity(Integer visitorCapacity) { this.visitorCapacity = visitorCapacity; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public MuseumType getType() { return type; }
    public void setType(MuseumType type) { this.type = type; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
}
