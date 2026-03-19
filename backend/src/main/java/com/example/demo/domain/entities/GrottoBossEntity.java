package com.example.demo.domain.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class GrottoBossEntity {

    @Id
    private short id;
    @Nonnull
    private String name;

    private int lp;
    private int mp;
    private int ep;
    private int gold;

    private int attack;
    private int defense;
    private int speed;

    //TODO move group to enum
    @Nonnull
    private String monsterGroup;

//    @OneToMany
//    @JoinColumn(referencedColumnName = "")
//    private List<GrottoEntity> grottoes;
}
