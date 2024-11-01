package be.kdg.water.service;

import be.kdg.water.domain.Inspectieoperatie;
import be.kdg.water.repository.InspectieoperatieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InspectieoperatieService {
    private final InspectieoperatieRepository inspectieoperatieRepository;

    public InspectieoperatieService(InspectieoperatieRepository inspectieoperatieRepository) {
        this.inspectieoperatieRepository = inspectieoperatieRepository;
    }

    public List<Inspectieoperatie> getNietGoedgekeurdeInspectieoperaties() {
        return inspectieoperatieRepository.findByGoedgekeurdFalse();
    }
}
