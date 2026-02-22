package com.example.prog5.service.interfaces.curator;


import com.example.prog5.domain.Curator;

import java.util.List;

public interface CuratorQueryService {
    List<Curator> getAllCurators();
    Curator getCuratorById(int id);
    List<Curator> getCuratorsByMuseum(int museumId);
}