package be.kdg.water.controller.api;

import be.kdg.water.domain.Schip;
import be.kdg.water.service.SchipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SchipRestController {
    private final SchipService schipService;

    public SchipRestController(SchipService schipService) {
        this.schipService = schipService;
    }

    @GetMapping("schip/{schipNr}")
    public ResponseEntity<Schip> getSchip(@PathVariable long schipNr) {
        return schipService.OverzichtSchip(schipNr)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
