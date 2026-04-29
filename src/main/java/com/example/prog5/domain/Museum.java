package com.example.prog5.domain;

import com.example.prog5.domain.enums.MuseumType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "museum")
public class Museum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "museum_id")
    private int museumID;

    @Column(nullable = false)
    private String name;

    @Column(name = "location")
    private String location;

    @Column(name = "established_date")
    private LocalDate establishedDate;

    @Column(name = "visitor_capacity")
    private int visitorCapacity;

    @Column(name = "rating")
    private double rating;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_public")
    private boolean isPublic;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private MuseumType type;

    @Column(name = "image_file_name")
    private String imageFileName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", referencedColumnName = "id")
    private ApplicationUser owner;

    @OneToMany(mappedBy = "museum", fetch = FetchType.LAZY)
    private List<ExhibitMuseum> exhibitMuseums = new ArrayList<>();

    @OneToMany(mappedBy = "museum", fetch = FetchType.LAZY)
    private List<Curator> curators = new ArrayList<>();

    public Museum() {}

    public int getMuseumID() { return museumID; }
    public void setMuseumID(int museumID) { this.museumID = museumID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getEstablishedDate() { return establishedDate; }
    public void setEstablishedDate(LocalDate establishedDate) { this.establishedDate = establishedDate; }

    public int getVisitorCapacity() { return visitorCapacity; }
    public void setVisitorCapacity(int visitorCapacity) { this.visitorCapacity = visitorCapacity; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isPublic() { return isPublic; }
    public void setPublic(boolean aPublic) { isPublic = aPublic; }

    public MuseumType getType() { return type; }
    public void setType(MuseumType type) { this.type = type; }

    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }

    public ApplicationUser getOwner() {
        return owner;
    }

    public void setOwner(final ApplicationUser owner) {
        this.owner = owner;
    }

    public List<ExhibitMuseum> getExhibitMuseums() { return exhibitMuseums; }

    public List<Curator> getCurators() { return curators; }
}
