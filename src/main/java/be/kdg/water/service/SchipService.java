package be.kdg.water.service;

import be.kdg.water.domain.Schip;
import be.kdg.water.repository.SchipRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SchipService {
 private final SchipRepository schipRepository;

    public SchipService(SchipRepository schipRepository) {
        this.schipRepository = schipRepository;
    }

    public Optional<Schip> OverzichtSchip(long schipNr) {
        return schipRepository.findSchipOperationsBySchipNr(schipNr);
    }
}
