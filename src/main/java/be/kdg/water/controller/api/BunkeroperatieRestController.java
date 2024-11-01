package be.kdg.water.controller.api;

import be.kdg.water.controller.dto.BunkeroperatieDto;
import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.service.BunkeroperatieService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BunkeroperatieRestController {
    private final BunkeroperatieService bunkeroperatieService;

    public BunkeroperatieRestController(BunkeroperatieService bunkeroperatieService) {
        this.bunkeroperatieService = bunkeroperatieService;
    }

    @PostMapping("/api/bunkeroperaties")
    @PreAuthorize("hasAuthority('bunkerofficier')")
    public ResponseEntity<BunkeroperatieDto> addBunkeroperatie(@RequestBody @Valid BunkeroperatieDto bunkeroperatieDto, BindingResult errors) {
        if(errors.hasErrors() || !bunkeroperatieService.canAddBunkerOperatie()){
            return ResponseEntity.badRequest().build();
        }
        Bunkeroperatie bunkeroperatie = this.bunkeroperatieService.addBunkerOperatie(
                bunkeroperatieDto.schipNr(),
                bunkeroperatieDto.tijdStip(),
                bunkeroperatieDto.status()
        );
        return ResponseEntity.ok(this.mapToDto(bunkeroperatie));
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
