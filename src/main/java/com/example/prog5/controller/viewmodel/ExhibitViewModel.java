package com.example.prog5.controller.viewmodel;

import com.example.prog5.domain.enums.ExhibitCategory;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class ExhibitViewModel {

    private Integer exhibitID;

    @NotEmpty(message = "Exhibit name is required")
    @Size(min = 2, max = 200, message = "Name must be between 2 and 200 characters")
    private String title;

    @NotEmpty(message = "Description is required")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private String description;

    @NotNull(message = "Creation date is required")
    @PastOrPresent(message = "Creation date cannot be in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate creationDate;

    @NotNull(message = "Number of items is required")
    @Min(value = 1, message = "Number of items must be greater than 0")
    private Integer numberOfItems;

    @NotNull(message = "Estimated value is required")
    @DecimalMin(value = "0.0", message = "Value cannot be negative")
    private Double estimatedValue;

    @NotNull(message = "Please select a category")
    private ExhibitCategory category;


    private String imageFileName;


    private Boolean onDisplay;


    public ExhibitViewModel() {
    }



    public Integer getExhibitID() { return exhibitID; }
    public void setExhibitID(Integer exhibitID) { this.exhibitID = exhibitID; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public Integer getNumberOfItems() { return numberOfItems; }
    public void setNumberOfItems(Integer numberOfItems) { this.numberOfItems = numberOfItems; }

    public Double getEstimatedValue() { return estimatedValue; }
    public void setEstimatedValue(Double estimatedValue) { this.estimatedValue = estimatedValue; }

    public ExhibitCategory getCategory() { return category; }
    public void setCategory(ExhibitCategory category) { this.category = category; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public Boolean getOnDisplay() { return onDisplay; }
    public void setOnDisplay(Boolean onDisplay) { this.onDisplay = onDisplay; }

}
