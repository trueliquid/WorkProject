package com.example.demo.domain.dtos;

import com.example.demo.domain.entities.GrottoEntity;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder
public record GrottoDto(
        @NotBlank(message = ERROR_MESSAGE_ID_REQUIRED)
        String id,

        @NotBlank(message = ERROR_MESSAGE_SEED_LENGTH)
        @Length(max = 4, message = ERROR_MESSAGE_SEED_LENGTH)
        String seed,
        @NotNull(message = ERROR_MESSAGE_RANK_REQUIRED)
        GrottoEntity.Rank rank,
        @NotBlank(message = ERROR_MESSAGE_RANK_ID_REQUIRED)
        String rankID,
        @Min(value = 1, message = ERROR_MESSAGE_LOCATION_RANGE)
        @Max(value = 150, message = ERROR_MESSAGE_LOCATION_RANGE)
        short location,

        @NotBlank(message = ERROR_MESSAGE_NAME_ELEMENT_REQUIRED)
        String nameElement,
        @NotBlank(message = ERROR_MESSAGE_NAME_ENVIRONMENT_REQUIRED)
        String nameEnvironment,
        @NotBlank(message = ERROR_MESSAGE_NAME_MODIFIER_REQUIRED)
        String nameModifier,
        @Min(value = 1, message = ERROR_MESSAGE_LEVEL_RANGE)
        @Max(value = 99, message = ERROR_MESSAGE_LEVEL_RANGE)
        byte level,
        @NotBlank(message = ERROR_MESSAGE_BOSS_REQUIRED)
        GrottoBossDto boss,
        @Min(value = 2, message = ERROR_MESSAGE_DEPTH_RANGE)
        @Max(value = 16, message = ERROR_MESSAGE_DEPTH_RANGE)
        byte depth,

        @NotNull(message = ERROR_MESSAGE_ENVIRONMENT_REQUIRED)
        GrottoEntity.Environment environment,
        @Min(value = 1, message = ERROR_MESSAGE_STARTING_MONSTER_RANK_RANGE)
        @Max(value = 9, message = ERROR_MESSAGE_STARTING_MONSTER_RANK_RANGE)
        byte startingMonsterRank
) {
    private static final String ERROR_MESSAGE_ID_REQUIRED = "id is required";
    private static final String ERROR_MESSAGE_SEED_LENGTH = "seed must be between 1 and 4 characters";
    private static final String ERROR_MESSAGE_RANK_REQUIRED = "rank is required";
    private static final String ERROR_MESSAGE_RANK_ID_REQUIRED = "rank id is required";
    private static final String ERROR_MESSAGE_LOCATION_RANGE = "location must be between 1 and 150";
    private static final String ERROR_MESSAGE_NAME_ELEMENT_REQUIRED = "name element is required";
    private static final String ERROR_MESSAGE_NAME_ENVIRONMENT_REQUIRED = "name environment is required";
    private static final String ERROR_MESSAGE_NAME_MODIFIER_REQUIRED = "name modifier is required";
    private static final String ERROR_MESSAGE_LEVEL_RANGE = "level must be between 1 and 99";
    private static final String ERROR_MESSAGE_BOSS_REQUIRED = "boss is required";
    private static final String ERROR_MESSAGE_DEPTH_RANGE = "depth must be between 2 and 16";
    private static final String ERROR_MESSAGE_STARTING_MONSTER_RANK_RANGE = "starting monster rank must be between 1 and 9";
    private static final String ERROR_MESSAGE_ENVIRONMENT_REQUIRED = "environment is required";
}
