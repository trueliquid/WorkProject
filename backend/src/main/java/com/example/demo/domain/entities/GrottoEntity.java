package com.example.demo.domain.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GrottoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @EqualsAndHashCode.Exclude
    private String id;

    @Setter
    @Nonnull
    private String owner;

    @Nonnull
    private String seed;

    @Nonnull
    private Rank rank;
    private short location;

    @Nonnull
    private String nameElement;
    @Nonnull
    private String nameEnvironment;
    @Nonnull
    private String nameModifier;
    private byte level;

    @Nonnull
    private Environment environment;
    private byte startingMonsterRank;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "boss_id", referencedColumnName = "id")
    @Nonnull
    private GrottoBossEntity boss;
    private byte depth;

    public enum Environment {
        CAVES,
        RUINS,
        ICE,
        WATER,
        FIRE
    }

    @Getter
    public enum Rank {
        ONE("02"),
        TWO("38"),
        THREE("3D"),
        FOUR("4C"),
        FIVE("51"),
        SIX("65"),
        SEVEN("79"),
        EIGHT("8D"),
        NINE("A1"),
        TEN("B5"),
        ELVEN("C9"),
        TWELVE("DD");

        private final String id;

        Rank(String identifier) {
            this.id = identifier;
        }
    }
}
