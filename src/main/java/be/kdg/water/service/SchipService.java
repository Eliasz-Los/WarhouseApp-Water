package be.kdg.water.service;

import be.kdg.water.domain.Dockoperatie;
import be.kdg.water.domain.Laadkade;
import be.kdg.water.domain.Schip;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.domain.util.SchipStatus;
import be.kdg.water.repository.SchipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class SchipService {
 private final SchipRepository schipRepository;
 private final LaadkadeService laadkadeService;
 private final Logger logger = LoggerFactory.getLogger(SchipService.class);
    private final DockoperatieService dockoperatieService;
    @Value("${water.current-time}")
 private LocalDateTime currentTime;

    public SchipService(SchipRepository schipRepository, LaadkadeService laadkadeService, DockoperatieService dockoperatieService) {
        this.schipRepository = schipRepository;
        this.laadkadeService = laadkadeService;
        this.dockoperatieService = dockoperatieService;
    }

    public Optional<Schip> OverzichtSchip(long schipNr) {
        return schipRepository.findSchipOperationsBySchipNr(schipNr);
    }

    public Schip addSchip(String naam, long schipNr, double capaciteit, long aankoopOrderNr, SchipStatus status, Laadkade laadkade ) {
        try{
            Schip schip = new Schip( naam, schipNr, capaciteit, aankoopOrderNr, status, laadkade);
            Dockoperatie dockoperatie = new Dockoperatie(currentTime, currentTime.plusHours(4), schipNr);
            dockoperatie.setLaadkade(laadkade);
            laadkade.getDockoperaties().add(dockoperatie);
            laadkadeService.saveLaadkade(laadkade);
            dockoperatieService.saveDockoperatie(dockoperatie);
            return schipRepository.save(schip);
        }catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("Error saving schip", ex);
        }

    }

    public SchipStatus checkStatus(long schipNr) {
        Schip schip = schipRepository.findSchipBySchipNr(schipNr)
                .orElseThrow(() -> new RuntimeException("Schip niet gevonden"));

        var operaties = schip.getLaadkade().getDockoperaties().stream().filter(d -> d.getSchipNr() == schipNr).toList();
        if (operaties.isEmpty()) {
            return SchipStatus.DOCKED;
        }

        for (Dockoperatie operatie : operaties) {
            if(operatie.getInspectieoperatie() == null || operatie.getBunkeroperatie() == null){
                return SchipStatus.DOCKED;
            }else if (operatie.getInspectieoperatie().isGoedgekeurd() && operatie.getBunkeroperatie().getStatus() == BunkerStatus.COMPLETED) {
                 schip.setStatus(SchipStatus.DEPARTED);
            } else if (operatie.getBunkeroperatie().getStatus() == BunkerStatus.SCHEDULED || BunkerStatus.IN_PROGRESS == operatie.getBunkeroperatie().getStatus()) {
                schip.setStatus(SchipStatus.LOADING);
            }
        }
        this.schipRepository.save(schip);
        return schip.getStatus();
    }


}
