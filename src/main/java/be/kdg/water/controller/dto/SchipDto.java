package be.kdg.water.controller.dto;

import be.kdg.water.domain.Laadkade;
import be.kdg.water.domain.util.SchipStatus;

import java.util.UUID;

public record SchipDto(
        UUID id, String naam, long schipNr, double capaciteit, long aankoopOrderNr, String grondstofType,SchipStatus status ,LaadkadeDto laadkade
) {}
