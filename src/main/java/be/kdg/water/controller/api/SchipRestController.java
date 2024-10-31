package be.kdg.water.controller.api;

import be.kdg.water.controller.dto.*;
import be.kdg.water.domain.Dockoperatie;
import be.kdg.water.domain.Schip;
import be.kdg.water.service.SchipService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class SchipRestController {
    private final SchipService schipService;

    public SchipRestController(SchipService schipService) {
        this.schipService = schipService;
    }

    @GetMapping("schip/{schipNr}")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    public ResponseEntity<SchipDto> getSchip(@PathVariable long schipNr) {
        return this.schipService.OverzichtSchip(schipNr)
                .map(s -> ResponseEntity.ok(this.mapToDto(s)))
                .orElse(ResponseEntity.notFound().build());
    }

    private SchipDto mapToDto(Schip schip) {
        LaadkadeDto laadkadeDto = null;
        if (schip.getLaadkade() != null) {
            laadkadeDto = new LaadkadeDto(
                    schip.getLaadkade().getId(),
                    schip.getLaadkade().getLocatie(),
                    schip.getLaadkade().getDockoperaties().stream()
                            .map(this::mapToDtoD)
                            .collect(Collectors.toList())
            );
        }
        return new SchipDto(
                schip.getId(),
                schip.getNaam(),
                schip.getSchipNr(),
                schip.getCapaciteitInTon(),
                schip.getAankoopOrderNr(),
                schip.getStatus(),
                laadkadeDto
        );
    }

    private DockoperatieDto mapToDtoD(Dockoperatie dockoperatie) {
        return new DockoperatieDto(
                dockoperatie.getId(),
                dockoperatie.getArriveerTijd(),
                dockoperatie.getVertrekTijd(),
                new InspectieoperatieDto(
                        dockoperatie.getInspectieoperatie().getId(),
                        dockoperatie.getInspectieoperatie().getSchipNr(),
                        dockoperatie.getInspectieoperatie().getTijdStip().toString(),
                        dockoperatie.getInspectieoperatie().isGoedgekeurd()
                ),
                new BunkeroperatieDto(
                        dockoperatie.getBunkeroperatie().getId(),
                        dockoperatie.getBunkeroperatie().getSchipNr(),
                        dockoperatie.getBunkeroperatie().getTijdStip(),
                        dockoperatie.getBunkeroperatie().getStatus()
                )
        );
    }
}