package com.example.demo.services.impl;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.entities.GrottoEntity;
import com.example.demo.domain.exceptions.NoSuchGrottoException;
import com.example.demo.domain.exceptions.NoSuchRankException;
import com.example.demo.domain.mappers.GrottoMapper;
import com.example.demo.repositories.GrottoRepository;
import com.example.demo.services.GrottoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GrottoServiceImpl implements GrottoService {

    private final GrottoRepository repository;
    private final GrottoMapper grottoMapper;

    @Override
    public List<GrottoDto> getAllGrottoesOfOwner(String owner) {
        return grottoMapper.toDto(repository.findAllByOwner(owner));
    }

    @Override
    public GrottoDto getGrotto(String id, String owner) throws NoSuchGrottoException {
        var grotto = repository.findById(id);

        if (grotto.isEmpty() || !grotto.get().getOwner().equals(owner)) {
            throw new NoSuchGrottoException(id);
        }

        return grottoMapper.toDto(grotto.get());
    }

    @Override
    public GrottoDto saveNewGrotto(CreateGrottoDto grotto, String owner) {
        return grottoMapper.toDto(repository.save(grottoMapper.fromCreateGrottoDto(grotto)));
    }

    @Override
    public GrottoDto deleteGrotto(String grottoId, String deleter) throws NoSuchGrottoException {
        Optional<GrottoEntity> grotto = repository.findById(grottoId);

        if (grotto.isEmpty() || !grotto.get().getOwner().equals(deleter)) {
            throw new NoSuchGrottoException(grottoId);
        }

        repository.deleteById(grottoId);
        return grottoMapper.toDto(grotto.get());
    }

    @Override
    public String getRankMinGrottoQuality(String rank) throws NoSuchRankException {
        try {
            return GrottoEntity.Rank.valueOf(rank).getId();
        } catch (IllegalArgumentException e) {
            throw new NoSuchRankException(rank);
        }
    }
}
