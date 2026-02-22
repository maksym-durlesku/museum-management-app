package com.example.prog5.repository;

import com.example.prog5.domain.Exhibit;
import com.example.prog5.domain.enums.ExhibitCategory;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExhibitJpaRepository extends JpaRepository<Exhibit, Integer> {
    List<Exhibit> findByCategory(ExhibitCategory category);


    List<Exhibit> findByTitleContainingIgnoreCase(String text);
    List<Exhibit> findByEstimatedValueGreaterThan(double value);

    @Query("""
    select distinct e
    from Exhibit e
    left join fetch e.exhibitMuseums em
    left join fetch em.museum m
    where e.exhibitID = :id
""")
    Optional<Exhibit> findByIdWithMuseums(int id);
}