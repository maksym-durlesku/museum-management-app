package com.example.prog5.repository;

import com.example.prog5.domain.Museum;
import com.example.prog5.domain.enums.MuseumType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MuseumJpaRepository extends JpaRepository<Museum, Integer> {

    List<Museum> findByType(MuseumType type);

    @Query("""
        select m
        from Museum m
        where (select count(em) from ExhibitMuseum em where em.museum = m) > :minCount
    """)
    List<Museum> findMuseumsWithMoreThan(int minCount);

    @Query("""
        select distinct m
        from Museum m
        left join fetch m.curators c
        where m.museumID = :id
    """)
    Optional<Museum> findByIdWithCurators(int id);

    List<Museum> findByNameContainingIgnoreCase(String text);
}
