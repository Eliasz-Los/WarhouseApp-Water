package be.kdg.water.service;

import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.Dockoperatie;
import be.kdg.water.domain.Inspectieoperatie;
import be.kdg.water.repository.DockoperatieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DockoperatieService {
    private final DockoperatieRepository dockoperatieRepository;
    private final Logger logger = LoggerFactory.getLogger(DockoperatieService.class);

    public DockoperatieService(DockoperatieRepository dockoperatieRepository) {
        this.dockoperatieRepository = dockoperatieRepository;
    }

    public void saveDockoperatie(Dockoperatie dockoperatie) {
        dockoperatieRepository.save(dockoperatie);
    }

    public void addBunkeroperatie(Bunkeroperatie bunkeroperatie) {
        long shipNr = bunkeroperatie.getSchipNr();
        Optional<Dockoperatie> dockoperatie = dockoperatieRepository.findDockoperatieBySchipNr(shipNr);
        if(dockoperatie.isPresent()){
            logger.info("Bunkeroperatie toegevoegd aan de juiste dockoperatie met schip nummer {}",dockoperatie.get().getSchipNr());
            dockoperatie.get().setBunkeroperatie(bunkeroperatie);
            dockoperatieRepository.save(dockoperatie.get());
        }
    }

    public void addInspectieoperatie(Inspectieoperatie inspectieoperatie) {
        long shipNr = inspectieoperatie.getSchipNr();
        Optional<Dockoperatie> dockoperatie = dockoperatieRepository.findDockoperatieBySchipNr(shipNr);
        if(dockoperatie.isPresent()){
            logger.info("Inspectieoperatie toegevoegd aan de juiste dockoperatie met schip nummer {}",dockoperatie.get().getSchipNr());
            dockoperatie.get().setInspectieoperatie(inspectieoperatie);
            dockoperatieRepository.save(dockoperatie.get());
        }
    }
}
