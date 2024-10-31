package be.kdg.water.controller.dto;


import be.kdg.water.domain.Dockoperatie;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public record LaadkadeDto(UUID id, String locatie, List<DockoperatieDto> dockoperatieDtos ) { //, Collection<Dockoperatie> dockoperatieDtos
}
