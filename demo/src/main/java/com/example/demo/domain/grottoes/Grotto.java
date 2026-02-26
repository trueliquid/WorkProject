package com.example.demo.domain.grottoes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@EqualsAndHashCode
public class Grotto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @EqualsAndHashCode.Exclude
    private String id;

    @Setter
    private String owner;

    private String seed;

    private Rank rank;
    private short location;

    private String nameElement;
    private String nameEnvironment;
    private String nameModifier;
    private byte level;

    private Environment environment;
    private byte startingMonsterRank;

    private String boss;
    private byte depth;
}
