package com.task.starwars.dto;

public record ReportDto(
        int totalMasters,
        int totalPadawans,
        double averagePadawansPerMaster
) {
}
