package com.example.prog5.repository;

import com.example.prog5.domain.Curator;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CuratorJpaRepository extends JpaRepository<Curator, Integer> {
    List<Curator> findByMuseum_MuseumID(int museumId);

    @Query("""
        select c
        from Curator c
        join fetch c.museum m
        where m.museumID = :museumId
    """)
    List<Curator> findByMuseumIdWithMuseum(int museumId);
}