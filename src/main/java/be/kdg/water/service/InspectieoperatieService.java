package be.kdg.water.service;

import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.Inspectieoperatie;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.repository.InspectieoperatieRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InspectieoperatieService {
    private final InspectieoperatieRepository inspectieoperatieRepository;
    private final DockoperatieService dockoperatieService;

    public InspectieoperatieService(InspectieoperatieRepository inspectieoperatieRepository, DockoperatieService dockoperatieService) {
        this.inspectieoperatieRepository = inspectieoperatieRepository;
        this.dockoperatieService = dockoperatieService;
    }

    public List<Inspectieoperatie> getNietGoedgekeurdeInspectieoperaties() {
        return inspectieoperatieRepository.findByGoedgekeurdFalse();
    }

    public List<Inspectieoperatie> getAlleInspectieoperaties(){
        return inspectieoperatieRepository.findAll();
    }

    public Inspectieoperatie addInspectieOperatie(long schipNr, LocalDateTime tijdStip, boolean goedgekeurd) {
        try {
            Inspectieoperatie inspectieoperatie = new Inspectieoperatie(schipNr, tijdStip, goedgekeurd);
            inspectieoperatieRepository.save(inspectieoperatie);
            dockoperatieService.addInspectieoperatie(inspectieoperatie);
            return inspectieoperatieRepository.save(inspectieoperatie);
        }
        catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("Error saving inspectieoperatie", ex);
        }
    }
}
