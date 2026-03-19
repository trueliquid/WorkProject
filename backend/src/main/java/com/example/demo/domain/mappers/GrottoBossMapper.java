package com.example.demo.domain.mappers;

import com.example.demo.domain.dtos.GrottoBossDto;
import com.example.demo.domain.entities.GrottoBossEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GrottoBossMapper {

    GrottoBossDto toDto(GrottoBossEntity boss);
}
