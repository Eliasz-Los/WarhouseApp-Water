package be.kdg.water.controller.api;

import be.kdg.water.controller.dto.*;
import be.kdg.water.domain.Dockoperatie;
import be.kdg.water.domain.Laadkade;
import be.kdg.water.domain.Schip;
import be.kdg.water.domain.util.SchipStatus;
import be.kdg.water.service.LaadkadeService;
import be.kdg.water.service.SchipService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class SchipRestController {
    private final SchipService schipService;
    private final LaadkadeService laadkadeService;

    public SchipRestController(SchipService schipService, LaadkadeService laadkadeService) {
        this.schipService = schipService;
        this.laadkadeService = laadkadeService;
    }

    @GetMapping("schepen/{schipNr}")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    public ResponseEntity<SchipDto> getSchip(@PathVariable long schipNr) {
        return this.schipService.OverzichtSchip(schipNr)
                .map(s -> ResponseEntity.ok(this.mapToDto(s)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("schepen")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    public ResponseEntity<SchipDto> addSchip(@RequestBody @Valid SchipDto schipDto, BindingResult errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.badRequest().build();
        }
        Laadkade laadkade = laadkadeService.findLaadkadeByLocatie(schipDto.laadkade().locatie())
                .orElseThrow(() -> new RuntimeException("Laadkade niet gevonden"));

        Schip schip = this.schipService.addSchip(
                schipDto.naam(),
                schipDto.schipNr(),
                schipDto.capaciteit(),
                schipDto.aankoopOrderNr(),
                schipDto.grondstofType(),
                schipDto.status(),
                laadkade
        );
        return ResponseEntity.ok(this.mapToDto(schip));
    }

    @GetMapping("schepen/{schipNr}/status")
    @PreAuthorize("hasAuthority('scheepskapitein')")
    public ResponseEntity<SchipStatus> checkStatus(@PathVariable long schipNr) {
        return ResponseEntity.ok(this.schipService.checkStatus(schipNr));
    }

    private SchipDto mapToDto(Schip schip) {
        LaadkadeDto laadkadeDto = null;
        if (schip.getLaadkade() != null) {
            laadkadeDto = new LaadkadeDto(
                    schip.getLaadkade().getId(),
                    schip.getLaadkade().getLocatie(),
                    schip.getLaadkade().getDockoperaties().stream()
                            .filter(d -> d.getSchipNr() == schip.getSchipNr())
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
                schip.getGrondstofType(),
                schip.getStatus(),
                laadkadeDto
        );
    }

    private DockoperatieDto mapToDtoD(Dockoperatie dockoperatie) {
        InspectieoperatieDto inspectieoperatieDto = null;
        BunkeroperatieDto bunkeroperatieDto = null;

        if (dockoperatie.getInspectieoperatie() != null) {
            inspectieoperatieDto = new InspectieoperatieDto(
                    dockoperatie.getInspectieoperatie().getId(),
                    dockoperatie.getInspectieoperatie().getSchipNr(),
                    dockoperatie.getInspectieoperatie().getTijdStip(),
                    dockoperatie.getInspectieoperatie().isGoedgekeurd()
            );
        }

        if (dockoperatie.getBunkeroperatie() != null) {
            bunkeroperatieDto = new BunkeroperatieDto(
                    dockoperatie.getBunkeroperatie().getId(),
                    dockoperatie.getBunkeroperatie().getSchipNr(),
                    dockoperatie.getBunkeroperatie().getTijdStip(),
                    dockoperatie.getBunkeroperatie().getStatus()
            );
        }

        return new DockoperatieDto(
                dockoperatie.getId(),
                dockoperatie.getArriveerTijd(),
                dockoperatie.getVertrekTijd(),
                inspectieoperatieDto,
                bunkeroperatieDto
        );
    }
}