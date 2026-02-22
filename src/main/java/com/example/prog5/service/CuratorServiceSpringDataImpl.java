package com.example.prog5.service;


import com.example.prog5.domain.Curator;
import com.example.prog5.repository.CuratorJpaRepository;
import com.example.prog5.service.interfaces.curator.CuratorQueryService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CuratorServiceSpringDataImpl implements CuratorQueryService {

    private final CuratorJpaRepository curatorJpaRepository;

    public CuratorServiceSpringDataImpl(CuratorJpaRepository curatorJpaRepository) {
        this.curatorJpaRepository = curatorJpaRepository;
    }


    @Override
    public List<Curator> getAllCurators() {
        return curatorJpaRepository.findAll();
    }

    @Override
    public Curator getCuratorById(int id) {
        return curatorJpaRepository.findById(id).orElse(null);
    }

    @Override
    public List<Curator> getCuratorsByMuseum(int museumId) {
        return curatorJpaRepository.findByMuseum_MuseumID(museumId);
    }
}