package com.task.starwars.dto;

import java.util.Optional;

public record PadawanUpdateDto(
        String name,
        Integer totalMissions,
        String rank
) { }
