package be.kdg.water.controller.api;

import be.kdg.water.controller.dto.BunkerStatusDto;
import be.kdg.water.controller.dto.BunkeroperatieDto;
import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.exception.ItemException;
import be.kdg.water.service.BunkeroperatieService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BunkeroperatieRestController {
    private final BunkeroperatieService bunkeroperatieService;

    public BunkeroperatieRestController(BunkeroperatieService bunkeroperatieService) {
        this.bunkeroperatieService = bunkeroperatieService;
    }

    @PostMapping("bunkeroperaties")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<BunkeroperatieDto> addBunkeroperatie(@RequestBody @Valid BunkeroperatieDto bunkeroperatieDto, BindingResult errors) {
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().build();
        }
        if(!bunkeroperatieService.canAddBunkerOperatie()){
            throw new ItemException("Er kan geen nieuwe bunkeroperatie worden toegevoegd de max per dag is bereikt.");
        }
        Bunkeroperatie bunkeroperatie = this.bunkeroperatieService.addBunkerOperatie(
                bunkeroperatieDto.schipNr(),
                bunkeroperatieDto.tijdStip(),
                bunkeroperatieDto.status()
        );
        return ResponseEntity.ok(this.mapToDto(bunkeroperatie));
    }

    @PutMapping("bunkeroperaties/{schipNr}")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<Bunkeroperatie> updateStatus(@PathVariable long schipNr, @RequestBody BunkerStatusDto statusDto) {
        return bunkeroperatieService.updateStatus(schipNr, statusDto.getBunkerStatus())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private BunkeroperatieDto mapToDto(Bunkeroperatie bunkeroperatie) {
        return new BunkeroperatieDto(
                bunkeroperatie.getId(),
                bunkeroperatie.getSchipNr(),
                bunkeroperatie.getTijdStip(),
                bunkeroperatie.getStatus()
        );
    }
}
