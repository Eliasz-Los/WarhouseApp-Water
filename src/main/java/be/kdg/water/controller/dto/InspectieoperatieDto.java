package be.kdg.water.controller.dto;

import java.util.UUID;

public record InspectieoperatieDto(UUID id, long schipNr, String tijdStip, boolean isGoedgekeurd) {
}
