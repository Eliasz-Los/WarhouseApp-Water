package be.kdg.water.controller.dto;

import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.Inspectieoperatie;

import java.time.LocalDateTime;
import java.util.UUID;

public record DockoperatieDto(UUID id, LocalDateTime arriveerTijd, LocalDateTime vertrekTijd,
                              InspectieoperatieDto inspectieoperatieDto,
                              BunkeroperatieDto bunkeroperatieDto) {
}
