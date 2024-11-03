package be.kdg.water.controller.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record InspectieoperatieDto(UUID id, long schipNr, LocalDateTime tijdStip, boolean isGoedgekeurd) {
}
