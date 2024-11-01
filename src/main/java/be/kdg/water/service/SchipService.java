package be.kdg.water.service;

import be.kdg.water.controller.dto.LaadkadeDto;
import be.kdg.water.controller.dto.SchipDto;
import be.kdg.water.domain.Laadkade;
import be.kdg.water.domain.Schip;
import be.kdg.water.domain.util.SchipStatus;
import be.kdg.water.repository.SchipRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class SchipService {
 private final SchipRepository schipRepository;

    public SchipService(SchipRepository schipRepository) {
        this.schipRepository = schipRepository;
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
}
