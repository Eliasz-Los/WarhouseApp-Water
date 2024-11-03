package be.kdg.water.controller.api;

import be.kdg.water.controller.dto.InspectieoperatieDto;
import be.kdg.water.domain.Inspectieoperatie;
import be.kdg.water.service.InspectieoperatieService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InspectieoperatieRestController {
    private final InspectieoperatieService inspectieoperatieService;

    public InspectieoperatieRestController(InspectieoperatieService inspectieoperatieService) {
        this.inspectieoperatieService = inspectieoperatieService;
    }

    @GetMapping("/inspectieoperaties")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<List<Inspectieoperatie>> getInspectieoperaties() {
        List<Inspectieoperatie> inspectieoperaties = inspectieoperatieService.getAlleInspectieoperaties();
        return ResponseEntity.ok(inspectieoperaties);
    }

    @GetMapping("/inspectieoperaties-open")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<List<Inspectieoperatie>> getOpenInspectieoperaties() {
        List<Inspectieoperatie> inspectieoperaties = inspectieoperatieService.getNietGoedgekeurdeInspectieoperaties();
        return ResponseEntity.ok(inspectieoperaties);
    }

    @PostMapping("/inspectieoperaties")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<InspectieoperatieDto> addInspectieoperatie(@RequestBody @Valid InspectieoperatieDto inspectieoperatieDto, BindingResult errors) {
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().build();
        }
        Inspectieoperatie inspectieoperatie = inspectieoperatieService.addInspectieOperatie(
                inspectieoperatieDto.schipNr(),
                inspectieoperatieDto.tijdStip(),
                inspectieoperatieDto.isGoedgekeurd()
        );
        return ResponseEntity.ok(this.mapToDto(inspectieoperatie));
    }

    private InspectieoperatieDto mapToDto(Inspectieoperatie inspectieoperatie) {
        return new InspectieoperatieDto(
                inspectieoperatie.getId(),
                inspectieoperatie.getSchipNr(),
                inspectieoperatie.getTijdStip(),
                inspectieoperatie.isGoedgekeurd()
        );
    }

}
