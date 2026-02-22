package com.example.prog5.domain;

import com.example.prog5.domain.enums.ExhibitCategory;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exhibit")
public class Exhibit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exhibit_id")
    private int exhibitID;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "creation_date")
    private LocalDate creationDate;

    @Column(name = "number_of_items")
    private int numberOfItems;

    @Column(name = "estimated_value")
    private double estimatedValue;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_on_display")
    private boolean isOnDisplay;

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private ExhibitCategory category;

    @Column(name = "image_file_name")
    private String imageFileName;

    @OneToMany(mappedBy = "exhibit", fetch = FetchType.LAZY)
    private List<ExhibitMuseum> exhibitMuseums = new ArrayList<>();

    public Exhibit() {}

    public int getExhibitID() { return exhibitID; }
    public void setExhibitID(int exhibitID) { this.exhibitID = exhibitID; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public int getNumberOfItems() { return numberOfItems; }
    public void setNumberOfItems(int numberOfItems) { this.numberOfItems = numberOfItems; }

    public double getEstimatedValue() { return estimatedValue; }
    public void setEstimatedValue(double estimatedValue) { this.estimatedValue = estimatedValue; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isOnDisplay() { return isOnDisplay; }
    public void setOnDisplay(boolean onDisplay) { isOnDisplay = onDisplay; }

    public ExhibitCategory getCategory() { return category; }
    public void setCategory(ExhibitCategory category) { this.category = category; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public List<ExhibitMuseum> getExhibitMuseums() { return exhibitMuseums; }
}
