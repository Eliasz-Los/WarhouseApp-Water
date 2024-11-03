package be.kdg.water.service;

import be.kdg.water.config.AppEigenschappen;
import be.kdg.water.controller.dto.LaadkadeDto;
import be.kdg.water.controller.dto.SchipDto;
import be.kdg.water.domain.Dockoperatie;
import be.kdg.water.domain.Laadkade;
import be.kdg.water.domain.Schip;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.domain.util.SchipStatus;
import be.kdg.water.repository.SchipRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class SchipService {
 private final SchipRepository schipRepository;
private final AppEigenschappen appEigenschappen;

    public SchipService(SchipRepository schipRepository, AppEigenschappen appEigenschappen) {
        this.schipRepository = schipRepository;
        this.appEigenschappen = appEigenschappen;
    }

    public Optional<Schip> OverzichtSchip(long schipNr) {
        return schipRepository.findSchipOperationsBySchipNr(schipNr);
    }

    public Schip addSchip(String naam, long schipNr, double capaciteit, long aankoopOrderNr, SchipStatus status, Laadkade laadkade ) {
        try{
            Schip schip = new Schip( naam, schipNr, capaciteit, aankoopOrderNr, status, laadkade);
            return schipRepository.save(schip);
        }catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("Error saving schip", ex);
        }

    }

    public SchipStatus checkStatus(long schipNr) {
        Schip schip = schipRepository.findSchipBySchipNr(schipNr)
                .orElseThrow(() -> new RuntimeException("Schip niet gevonden"));

        var operaties = schip.getLaadkade().getDockoperaties();
        if (operaties.isEmpty()) {
            return SchipStatus.DOCKED;
        }

        for (Dockoperatie operatie : operaties) {
            if (operatie.getInspectieoperatie().isGoedgekeurd() && operatie.getBunkeroperatie().getStatus() == BunkerStatus.COMPLETED) {
                return SchipStatus.DEPARTED;
            } else if (operatie.getBunkeroperatie().getStatus() == BunkerStatus.SCHEDULED || BunkerStatus.IN_PROGRESS == operatie.getBunkeroperatie().getStatus()) {
                return SchipStatus.LOADING;
            }
        }
        return SchipStatus.DOCKED;
    }


}
