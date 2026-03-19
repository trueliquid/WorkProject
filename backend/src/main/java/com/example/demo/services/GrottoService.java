package com.example.demo.services;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.exceptions.BossNotFoundException;
import com.example.demo.domain.exceptions.NoSuchGrottoException;
import com.example.demo.domain.exceptions.NoSuchRankException;

import java.util.List;

public interface GrottoService {

    List<GrottoDto> getAllGrottoesOfOwner(String owner);

    GrottoDto getGrotto(String id, String owner) throws NoSuchGrottoException;

    GrottoDto saveNewGrotto(CreateGrottoDto grotto, String owner) throws BossNotFoundException;

    GrottoDto deleteGrotto(String grottoId, String deleter) throws NoSuchGrottoException;

    String getRankMinGrottoQuality(String rank) throws NoSuchRankException;
}
