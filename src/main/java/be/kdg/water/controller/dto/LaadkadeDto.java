package be.kdg.water.controller.dto;


import java.util.List;
import java.util.UUID;

public record LaadkadeDto(UUID id, String locatie, List<DockoperatieDto> dockoperatieDtos ) {
}
