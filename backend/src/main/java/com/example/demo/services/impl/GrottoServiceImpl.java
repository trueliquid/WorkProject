package com.example.demo.services.impl;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.entities.GrottoBossEntity;
import com.example.demo.domain.entities.GrottoEntity;
import com.example.demo.domain.exceptions.BossNotFoundException;
import com.example.demo.domain.exceptions.NoSuchGrottoException;
import com.example.demo.domain.exceptions.NoSuchRankException;
import com.example.demo.domain.mappers.GrottoMapper;
import com.example.demo.repositories.GrottoBossRepository;
import com.example.demo.repositories.GrottoRepository;
import com.example.demo.services.GrottoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GrottoServiceImpl implements GrottoService {

    private final GrottoRepository grottoRepository;
    private final GrottoBossRepository grottoBossRepository;
    private final GrottoMapper grottoMapper;

    @Override
    public List<GrottoDto> getAllGrottoesOfOwner(String owner) {
        return grottoMapper.toDto(grottoRepository.findAllByOwner(owner));
    }

    @Override
    public GrottoDto getGrotto(String id, String owner) throws NoSuchGrottoException {
        var grotto = grottoRepository.findById(id);

        if (grotto.isEmpty() || !grotto.get().getOwner().equals(owner)) {
            throw new NoSuchGrottoException(id);
        }

        return grottoMapper.toDto(grotto.get());
    }

    @Override
    public GrottoDto saveNewGrotto(CreateGrottoDto grotto, String owner) throws BossNotFoundException {
//        GrottoBossEntity boss = grottoBossRepository.findByName(grotto.boss());
        GrottoBossEntity boss = grottoBossRepository.findAll().iterator().next();
        if (boss == null) {
            throw new BossNotFoundException(grotto.boss());
        }

        GrottoEntity grottoEntity = grottoMapper.fromCreateGrottoDto(grotto);
        grottoEntity.setBoss(boss);
        return grottoMapper.toDto(grottoRepository.save(grottoEntity));
    }

    @Override
    public GrottoDto deleteGrotto(String grottoId, String deleter) throws NoSuchGrottoException {
        Optional<GrottoEntity> grotto = grottoRepository.findById(grottoId);

        if (grotto.isEmpty() || !grotto.get().getOwner().equals(deleter)) {
            throw new NoSuchGrottoException(grottoId);
        }

        grottoRepository.deleteById(grottoId);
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
