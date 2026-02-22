package com.example.prog5.domain;

import jakarta.persistence.*;

@Entity
@Table(
        name = "exhibit_museum",
        uniqueConstraints = @UniqueConstraint(
                name = "u_exhibit_museum",
                columnNames = {"exhibit_id", "museum_id"}
        )
)
public class ExhibitMuseum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exhibit_id", referencedColumnName = "exhibit_id", nullable = false)
    private Exhibit exhibit;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "museum_id", referencedColumnName = "museum_id", nullable = false)
    private Museum museum;

    public ExhibitMuseum() {}

    public Integer getId() { return id; }

    public Exhibit getExhibit() { return exhibit; }
    public void setExhibit(Exhibit exhibit) { this.exhibit = exhibit; }

    public Museum getMuseum() { return museum; }
    public void setMuseum(Museum museum) { this.museum = museum; }
}
