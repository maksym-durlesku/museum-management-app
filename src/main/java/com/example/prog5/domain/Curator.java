package com.example.prog5.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "curator")
public class Curator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "curator_id")
    private int curatorID;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "specialization")
    private String specialization;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "years_experience")
    private int yearsExperience;

    @Column(name = "salary")
    private double salary;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(name = "is_certified")
    private boolean isCertified;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "museum_id")
    private Museum museum;

    public Curator() {}

    public Curator(int curatorID, String fullName, String specialization, LocalDate hireDate,
                   int yearsExperience, double salary, String profileImageUrl, boolean isCertified) {
        this.curatorID = curatorID;
        this.fullName = fullName;
        this.specialization = specialization;
        this.hireDate = hireDate;
        this.yearsExperience = yearsExperience;
        this.salary = salary;
        this.profileImageUrl = profileImageUrl;
        this.isCertified = isCertified;
    }

    public int getCuratorID() { return curatorID; }
    public void setCuratorID(int curatorID) { this.curatorID = curatorID; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public int getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(int yearsExperience) { this.yearsExperience = yearsExperience; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public boolean isCertified() { return isCertified; }
    public void setCertified(boolean certified) { isCertified = certified; }

    public Museum getMuseum() { return museum; }
    public void setMuseum(Museum museum) { this.museum = museum; }
}
