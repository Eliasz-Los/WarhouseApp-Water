package be.kdg.water.controller.api;

import be.kdg.water.domain.Inspectieoperatie;
import be.kdg.water.service.InspectieoperatieService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InspectieoperatieController {
    private final InspectieoperatieService inspectieoperatieService;

    public InspectieoperatieController(InspectieoperatieService inspectieoperatieService) {
        this.inspectieoperatieService = inspectieoperatieService;
    }

    @GetMapping("/inspectieoperaties")
    @PreAuthorize("hasAuthority('inspecteur')")
    public ResponseEntity<List<Inspectieoperatie>> getInspectieoperaties() {
        List<Inspectieoperatie> inspectieoperaties = inspectieoperatieService.getNietGoedgekeurdeInspectieoperaties();
        if(inspectieoperaties.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        else {
            return ResponseEntity.ok(inspectieoperaties);
        }
    }
}
