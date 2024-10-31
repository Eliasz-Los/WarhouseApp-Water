package be.kdg.water.controller.dto;

import be.kdg.water.domain.util.BunkerStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record BunkeroperatieDto(UUID id, long schipNr, LocalDateTime tijdStip, BunkerStatus status) {
}
