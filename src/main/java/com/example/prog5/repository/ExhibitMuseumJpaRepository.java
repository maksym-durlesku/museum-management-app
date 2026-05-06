package com.example.prog5.repository;

import com.example.prog5.domain.ExhibitMuseum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExhibitMuseumJpaRepository extends JpaRepository<ExhibitMuseum, Integer> {

    @Query("""
        select em
        from ExhibitMuseum em
        join fetch em.exhibit e
        where em.museum.museumID = :museumId
    """)
    List<ExhibitMuseum> findByMuseumIdWithExhibit(int museumId);

    void deleteByMuseum_MuseumID(int museumId);

    @Modifying
    @Transactional
    void deleteByExhibit_ExhibitID(int exhibitId);
}