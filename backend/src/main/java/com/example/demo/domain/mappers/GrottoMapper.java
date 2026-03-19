package com.example.demo.domain.mappers;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.entities.GrottoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(uses = GrottoBossMapper.class, componentModel = "spring")
public interface GrottoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "boss", ignore = true)
    GrottoEntity fromCreateGrottoDto(CreateGrottoDto dto);

    @Mapping(target = "rankID", source = "rank.id")
    GrottoDto toDto(GrottoEntity entity);

    List<GrottoDto> toDto(List<GrottoEntity> entities);
}
